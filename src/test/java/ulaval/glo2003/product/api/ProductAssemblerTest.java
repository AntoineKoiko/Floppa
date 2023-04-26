package ulaval.glo2003.product.api;

import static com.google.common.truth.Truth.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.buyer.domain.OfferHistoryDto;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.product.domain.*;

class ProductAssemblerTest {

  private ProductAssembler productAssembler;
  private ProductRequest productRequest;
  private ProductFactory productFactory;
  private UUID sellerId;

  @BeforeEach
  void setUp() {
    productRequest = new ProductRequest();
    productFactory = new ProductFactory();

    productAssembler = new ProductAssembler();
    sellerId = UUID.randomUUID();
  }

  @Test
  void givenValidInformation_whenToDto_expectProductDto()
    throws InvalidParameterException, MissingParameterException, ItemNotFoundException {
    productRequest.title = "Test Product";
    productRequest.description = "This is a test product";
    productRequest.category = "electronics";
    productRequest.suggestedPrice = 10.0;

    ProductDto productDto = productAssembler.sellProductRequestToDto(
      productRequest,
      sellerId.toString()
    );

    assertNotNull(productDto);
    assertEquals(productDto.title, productRequest.title);
    assertEquals(productDto.description, productRequest.description);
    assertEquals(productDto.category.toString(), productRequest.category);
    assertEquals(productDto.suggestedPrice.getValue(), productRequest.suggestedPrice);
    assertEquals(productDto.sellerId, sellerId);
  }

  @Test
  void givenNullSellerId_whenToDto_expectThrowsInvalidParameterException() {
    UUID nullSellerId = null;
    productRequest.title = "Test Product";
    productRequest.description = "This is a test product";
    productRequest.category = "electronics";
    productRequest.suggestedPrice = 10.0;

    assertThrows(
      MissingParameterException.class,
      () -> productAssembler.sellProductRequestToDto(productRequest, null)
    );
  }

  @Test
  void givenMissingTitle_whenToDto_expectThrowsMissingParameterException() {
    productRequest.description = "This is a test product";
    productRequest.category = "electronics";
    productRequest.suggestedPrice = 10.0;

    assertThrows(
      MissingParameterException.class,
      () -> productAssembler.sellProductRequestToDto(productRequest, sellerId.toString())
    );
  }

  @Test
  void givenMissingDescription_whenToDto_expectThrowsMissingParameterException() {
    productRequest.title = "Test Product";
    productRequest.category = "ELECTRONICS";
    productRequest.suggestedPrice = 10.0;

    assertThrows(
      MissingParameterException.class,
      () -> productAssembler.sellProductRequestToDto(productRequest, sellerId.toString())
    );
  }

  @Test
  void givenMissingCategory_whenToDto_expectThrowsMissingParameterException() {
    productRequest.title = "Test Product";
    productRequest.description = "This is a test product";
    productRequest.suggestedPrice = 10.0;

    assertThrows(
      MissingParameterException.class,
      () -> productAssembler.sellProductRequestToDto(productRequest, sellerId.toString())
    );
  }

  @Test
  void givenMissingSuggestedPrice_whenToDto_expectThrowsMissingParameterException() {
    productRequest.title = "Test Product";
    productRequest.description = "This is a test product";
    productRequest.category = "ELECTRONICS";

    assertThrows(
      MissingParameterException.class,
      () -> productAssembler.sellProductRequestToDto(productRequest, sellerId.toString())
    );
  }

  @Test
  void givenEmptyTitle_whenToDto_expectThrowsInvalidParameterException() {
    productRequest.title = "";
    productRequest.description = "This is a test product";
    productRequest.category = "ELECTRONICS";
    productRequest.suggestedPrice = 10.0;

    assertThrows(
      InvalidParameterException.class,
      () -> productAssembler.sellProductRequestToDto(productRequest, sellerId.toString())
    );
  }

  @Test
  void givenEmptyDescription_whenToDto_expectThrowsInvalidParameterException() {
    productRequest.title = "Test Product";
    productRequest.description = "";
    productRequest.category = "ELECTRONICS";
    productRequest.suggestedPrice = 10.0;

    assertThrows(
      InvalidParameterException.class,
      () -> productAssembler.sellProductRequestToDto(productRequest, sellerId.toString())
    );
  }

  @Test
  void givenEmptyCategory_whenToDto_expectThrowsInvalidParameterException() {
    productRequest.title = "Test Product";
    productRequest.description = "This is a test product";
    productRequest.category = "";
    productRequest.suggestedPrice = 10.0;

    assertThrows(
      InvalidParameterException.class,
      () -> productAssembler.sellProductRequestToDto(productRequest, sellerId.toString())
    );
  }

  @Test
  void givenSuggestedPriceLessThanOne_whenToDto_expectInvalidParameterException() {
    productRequest.title = "Test Product";
    productRequest.description = "This is a test product";
    productRequest.category = "ELECTRONICS";
    productRequest.suggestedPrice = 0.8;

    assertThrows(
      InvalidParameterException.class,
      () -> productAssembler.sellProductRequestToDto(productRequest, sellerId.toString())
    );
  }

  @Test
  void givenValidInformation_whenToDto_expectSearchProductFilterDto()
    throws InvalidParameterException, MissingParameterException {
    Optional<String> sellerId = Optional.of(UUID.randomUUID().toString());
    Optional<String> title = Optional.of("test product");
    Optional<String> category = Optional.of("electronics");
    Optional<String> minimumPrice = Optional.of("10.5");
    Optional<String> maximumPrice = Optional.of("20.5");

    SearchProductFilterDto searchProductFilterDto = productAssembler.sellProductRequestToDto(
      sellerId,
      title,
      category,
      minimumPrice,
      maximumPrice
    );

    assertNotNull(searchProductFilterDto);
    assertTrue(sellerId.get().equals(searchProductFilterDto.sellerId.get().toString()));
    assertEquals(title, searchProductFilterDto.title);
    assertEquals(category.toString(), searchProductFilterDto.category.toString());
    assertEquals(
      new Amount(Double.parseDouble(minimumPrice.orElse(""))).getValue(),
      searchProductFilterDto.minimumPrice.orElse(new Amount(0)).getValue()
    );
    assertEquals(
      new Amount(Double.parseDouble(maximumPrice.orElse(""))).getValue(),
      searchProductFilterDto.maximumPrice.orElse(new Amount(0)).getValue()
    );
  }

  @Test
  void givenInvalidCategory_whenSearchProductFilterDtoToDto_expectThrowsInvalidParameterException() {
    assertThrows(
      InvalidParameterException.class,
      () ->
        productAssembler.sellProductRequestToDto(
          Optional.empty(),
          Optional.empty(),
          Optional.of("invalid_category"),
          Optional.empty(),
          Optional.empty()
        )
    );
  }

  @Test
  void givenInvalidMinimumPrice_whenSearchProductFilterDtoToDto_expectThrowsInvalidParameterException() {
    assertThrows(
      InvalidParameterException.class,
      () ->
        productAssembler.sellProductRequestToDto(
          Optional.empty(),
          Optional.empty(),
          Optional.empty(),
          Optional.of("not a number"),
          Optional.empty()
        )
    );
  }

  @Test
  void givenInvalidMaximumPrice_whenSearchProductFilterDtoToDto_expectThrowsInvalidParameterException() {
    assertThrows(
      InvalidParameterException.class,
      () ->
        productAssembler.sellProductRequestToDto(
          Optional.empty(),
          Optional.empty(),
          Optional.empty(),
          Optional.empty(),
          Optional.of("not a number")
        )
    );
  }

  @Test
  void givenValidInformation_sellProductRequestToDto_expectSellProductDto()
    throws MissingParameterException {
    SellProductRequest sellProductRequest = new SellProductRequest();
    sellProductRequest.username = "Joe";
    UUID productId = UUID.randomUUID();
    UUID sellerId = UUID.randomUUID();

    SellProductDto sellProductDto = productAssembler.sellProductRequestToDto(
      sellProductRequest,
      productId,
      sellerId
    );

    assertEquals(sellProductDto.username, sellProductRequest.username);
    assertEquals(sellProductDto.productId, productId);
    assertEquals(sellProductDto.sellerId, sellerId);
  }

  @Test
  void givenMissingUsername_sellProductRequestToDto_expectThrowsMissingParameterException() {
    SellProductRequest sellProductRequest = new SellProductRequest();
    sellProductRequest.username = null;
    UUID productId = UUID.randomUUID();
    UUID sellerId = UUID.randomUUID();

    assertThrows(
      MissingParameterException.class,
      () ->
        productAssembler.sellProductRequestToDto(sellProductRequest, productId, sellerId)
    );
  }

  @Test
  void givenMissingProductId_sellProductRequestToDto_expectThrowsMissingParameterException() {
    SellProductRequest sellProductRequest = new SellProductRequest();
    sellProductRequest.username = "Joe";
    UUID productId = null;
    UUID sellerId = UUID.randomUUID();

    assertThrows(
      MissingParameterException.class,
      () ->
        productAssembler.sellProductRequestToDto(sellProductRequest, productId, sellerId)
    );
  }

  @Test
  void givenMissingSellerId_sellProductRequestToDto_expectThrowsMissingParameterException() {
    SellProductRequest sellProductRequest = new SellProductRequest();
    sellProductRequest.username = "Joe";
    UUID productId = UUID.randomUUID();
    UUID sellerId = null;

    assertThrows(
      MissingParameterException.class,
      () ->
        productAssembler.sellProductRequestToDto(sellProductRequest, productId, sellerId)
    );
  }

  @Test
  void givenValidInformation_productToOfferHistoryDto_expectOfferHistoryDtos() {
    String aSellerName = "Joe";
    String aBuyerUserName = "Jesus";
    List<Product> products = new ArrayList<>();
    List<String> sellersUsernames = new ArrayList<>();

    Product aProduct = productFactory.createProduct(
      new ProductDto(
        "A title",
        "A description",
        new Amount(10),
        ProductCategory.other,
        sellerId
      )
    );

    Offer anOffer = new Offer(
      "A message",
      new Amount(15),
      aProduct.getId(),
      aBuyerUserName,
      SelectedStatus.notselected,
      LocalDateTime.now()
    );

    aProduct.addOffer(anOffer);
    products.add(aProduct);
    sellersUsernames.add(aSellerName);

    List<OfferHistoryDto> offerHistory = productAssembler.productToOfferHistoryDto(
      products,
      sellersUsernames,
      aBuyerUserName
    );

    OfferHistoryDto firstOffer = offerHistory.get(0);

    assertThat(firstOffer.sellerName).isEqualTo(aSellerName);
    assertThat(firstOffer.offeredPrice).isEqualTo(anOffer.getAmount().getValue());
    assertThat(firstOffer.productName).isEqualTo(aProduct.getTitle());
    assertThat(firstOffer.selectedStatus)
      .isEqualTo(anOffer.getSelectedStatus().toString());
    assertThat(firstOffer.createdAt).isEqualTo(anOffer.getCreatedAt().toString());
  }
}
