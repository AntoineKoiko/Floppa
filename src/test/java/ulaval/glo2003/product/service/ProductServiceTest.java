package ulaval.glo2003.product.service;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.checkerframework.checker.units.qual.A;
import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.app.exceptions.NotPermittedException;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.PhoneNumber;
import ulaval.glo2003.product.domain.*;
import ulaval.glo2003.product.domain.Offer;
import ulaval.glo2003.product.domain.OfferFactory;
import ulaval.glo2003.product.domain.SelectedStatus;
import ulaval.glo2003.seller.domain.Seller;
import ulaval.glo2003.seller.domain.SellerRepository;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

  private final UUID productId = UUID.randomUUID();

  private final UUID sellerId = UUID.randomUUID();
  private final List<Offer> offers = new ArrayList<>();

  private ProductDto productDto = new ProductDto(
    "Pink hairbrush",
    "Pink and all.",
    new Amount(15.69),
    ProductCategory.beauty,
    sellerId
  );

  private Product product = new Product(
    productId,
    productDto.title,
    productDto.description,
    new Amount(15.69),
    ProductCategory.beauty,
    LocalDateTime.now(),
    SaleStatus.ongoing,
    sellerId,
    offers
  );

  private Seller seller = new Seller(
    productDto.sellerId,
    "John Doe",
    LocalDate.now().minusYears(21),
    new Email("test@mail.ca"),
    new PhoneNumber("01112223333"),
    "A bio",
    LocalDateTime.now()
  );

  private Offer offer = new Offer(
    "Message",
    new Amount(5),
    productId,
    "Joe",
    SelectedStatus.notselected,
    LocalDateTime.now()
  );

  @Mock
  private ProductFactory productFactory;

  @Mock
  private SellerRepository sellerRepository;

  @Mock
  private ProductRepository productRepository;

  @Mock
  private OfferFactory offerFactory;

  @Mock
  private ProductDtoMapper productDtoMapper;

  @Mock
  private Product productMock;

  @Mock
  private Offer offerMock;

  @InjectMocks
  private ProductService productService;

  @Test
  void givenProductDtoAssertThatProductServiceSaveProduct() throws ItemNotFoundException {
    when(productFactory.createProduct(productDto)).thenReturn(product);

    productService.saveProduct(productDto);

    verify(productRepository, times(1)).save(product);
  }

  @Test
  void givenProductIdAssertThatProductServiceSearchProductSeller()
    throws ItemNotFoundException {
    when(productRepository.findById(productId)).thenReturn(productMock);
    when(productMock.getSellerId()).thenReturn(sellerId);
    when(sellerRepository.findById(productDto.sellerId)).thenReturn(seller);

    productService.fetchProduct(product.getId());

    verify(productRepository, times(1)).findById(product.getId());
    verify(sellerRepository, times(1)).findById(productDto.sellerId);
  }

  @Test
  void givenFilterFetchAllProductReturnListProductDto() throws ItemNotFoundException {
    Optional<UUID> optionalSellerId = Optional.of(sellerId);
    SearchProductFilterDto filters = new SearchProductFilterDto(
      optionalSellerId,
      Optional.empty(),
      Optional.empty(),
      Optional.empty(),
      Optional.empty()
    );
    List<Product> products = new ArrayList<>();
    products.add(product);
    products.add(product);
    when(productRepository.findWithFilters(filters)).thenReturn(products);

    productService.fetchAllProducts(filters);

    verify(productRepository, times(1)).findWithFilters(filters);
    verify(sellerRepository, times(products.size())).findById(sellerId);
  }

  @Test
  void givenValidCreateOfferDtoAddOfferToProductAddOfferIsCalled()
    throws ItemNotFoundException, InvalidParameterException, NotPermittedException, MissingParameterException {
    Amount amount = new Amount(33.33);
    String username = "buyerUserName";
    String message =
      "Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor! ";
    CreateOfferDto createOfferDto = new CreateOfferDto(
      message,
      amount,
      productId,
      username
    );

    when(offerFactory.CreateOffer(createOfferDto)).thenReturn(offerMock);
    when(productRepository.findById(productId)).thenReturn(productMock);
    when(productMock.hasOfferWithUsername("buyerUserName")).thenReturn(false);
    when(productMock.isPriceAcceptable(amount)).thenReturn(true);

    productService.addOfferToProduct(createOfferDto);

    verify(productRepository, times(1)).findById(productId);
    verify(productMock, times(1)).addOffer(offerMock);
  }

  @Test
  void givenOfferForSoldProduct_whenCreateOfferDto_expectsThrowNotPermittedException()
    throws ItemNotFoundException {
    Amount amount = new Amount(100);
    String username = "buyerUserName";
    String message =
      "Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor! ";
    CreateOfferDto createOfferDto = new CreateOfferDto(
      message,
      amount,
      productId,
      username
    );

    product.setSaleStatusToSold();

    when(productRepository.findById(productId)).thenReturn(product);

    assertThrows(
      NotPermittedException.class,
      () -> productService.addOfferToProduct(createOfferDto)
    );
  }

  @Test
  void givenInvalidMessageInCreateOfferDtoThrowInvalidParameterException()
    throws ItemNotFoundException {
    Amount amount = new Amount(33.33);
    String username = "buyerUserName";
    String message = "Hodor!";
    CreateOfferDto createOfferDto = new CreateOfferDto(
      message,
      amount,
      productId,
      username
    );

    when(productRepository.findById(productId)).thenReturn(productMock);
    when(productMock.hasOfferWithUsername("buyerUserName")).thenReturn(false);
    when(productMock.isPriceAcceptable(amount)).thenReturn(true);

    assertThrows(
      InvalidParameterException.class,
      () -> productService.addOfferToProduct(createOfferDto)
    );
  }

  @Test
  void givenOfferAlreadyMadeByUserNameInCreateOfferDtoThrowNotPermittedException()
    throws ItemNotFoundException {
    Amount amount = new Amount(33.33);
    String username = "buyerUserName";
    String message =
      "Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor! ";
    CreateOfferDto createOfferDto = new CreateOfferDto(
      message,
      amount,
      productId,
      username
    );

    when(productRepository.findById(productId)).thenReturn(productMock);
    when(productMock.hasOfferWithUsername("buyerUserName")).thenReturn(true);

    assertThrows(
      NotPermittedException.class,
      () -> productService.addOfferToProduct(createOfferDto)
    );
  }

  @Test
  void givenOfferWithUnacceptablePrice_whenCreateOfferDto_ThrowsInvalidParameterException()
    throws ItemNotFoundException {
    Amount amount = new Amount(33.33);
    String username = "buyerUserName";
    String message =
      "Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor! ";
    CreateOfferDto createOfferDto = new CreateOfferDto(
      message,
      amount,
      productId,
      username
    );

    when(productRepository.findById(productId)).thenReturn(productMock);
    when(productMock.hasOfferWithUsername("buyerUserName")).thenReturn(false);
    when(productMock.isPriceAcceptable(amount)).thenReturn(false);
    when(productMock.getSuggestedPrice()).thenReturn(amount);

    assertThrows(
      InvalidParameterException.class,
      () -> productService.addOfferToProduct(createOfferDto)
    );
  }

  @Test
  void givenValidData_whenSellProduct_expectOfferSelectedStatusIsSetToSelected()
    throws ItemNotFoundException, NotPermittedException {
    offers.add(offer);
    product.setOffers(offers);

    when(sellerRepository.findById(seller.getId())).thenReturn(seller);
    when(productRepository.findById(product.getId())).thenReturn(product);

    assertEquals(offer.getSelectedStatus(), SelectedStatus.notselected);
    assertEquals(product.getSaleStatus(), SaleStatus.ongoing);

    SellProductDto sellProductDto = new SellProductDto(
      offer.getBuyerUserName(),
      product.getId(),
      seller.getId()
    );
    productService.sellProduct(sellProductDto);

    verify(sellerRepository, times(1)).findById(sellerId);
    verify(productRepository, times(1)).findById(productId);
    assertEquals(offer.getSelectedStatus(), SelectedStatus.selected);
  }

  @Test
  void givenValidData_whenSellProduct_expectOfferSaleStatusIsSetToSold()
    throws ItemNotFoundException, NotPermittedException {
    offers.add(offer);
    product.setOffers(offers);

    when(sellerRepository.findById(seller.getId())).thenReturn(seller);
    when(productRepository.findById(product.getId())).thenReturn(product);

    assertEquals(offer.getSelectedStatus(), SelectedStatus.notselected);
    assertEquals(product.getSaleStatus(), SaleStatus.ongoing);

    SellProductDto sellProductDto = new SellProductDto(
      offer.getBuyerUserName(),
      product.getId(),
      seller.getId()
    );
    productService.sellProduct(sellProductDto);

    verify(sellerRepository, times(1)).findById(sellerId);
    verify(productRepository, times(1)).findById(productId);
    assertEquals(product.getSaleStatus(), SaleStatus.sold);
  }

  @Test
  void givenSoldProduct_whenSellProduct_throwNotPermittedException()
    throws ItemNotFoundException {
    product.setSaleStatusToSold();

    when(sellerRepository.findById(seller.getId())).thenReturn(seller);
    when(productRepository.findById(product.getId())).thenReturn(product);

    SellProductDto sellProductDto = new SellProductDto(
      offer.getBuyerUserName(),
      product.getId(),
      seller.getId()
    );

    assertThrows(
      NotPermittedException.class,
      () -> productService.sellProduct(sellProductDto)
    );
  }

  @Test
  void whenGetBuyerProductsBids_expectFindByBuyerIsCalled() {
    final String buyerUsername = "Joe";
    productService.getBuyerProductsBids(buyerUsername);

    verify(productRepository, times(1)).findByBuyer(buyerUsername);
  }

  @Test
  void givenNotEmptyProductList_whenGetSellerUsername_expectFindSellerNameIsCalled()
    throws ItemNotFoundException {
    final UUID sellerId = UUID.randomUUID();
    List<Product> products = new ArrayList<>();
    Product product = new Product(
      UUID.randomUUID(),
      "A title",
      "A description",
      new Amount(10),
      ProductCategory.housing,
      LocalDateTime.now(),
      SaleStatus.ongoing,
      sellerId,
      new ArrayList<>()
    );

    products.add(product);
    productService.getSellerUsername(products);

    verify(sellerRepository, times(1)).findSellerName(sellerId);
  }

  @Test
  void givenEmptyProductList_whenGetSellerUsername_expectFindSellerNameIsNotCalled()
    throws ItemNotFoundException {
    final UUID sellerId = UUID.randomUUID();
    List<Product> products = new ArrayList<>();

    productService.getSellerUsername(products);

    verify(sellerRepository, times(0)).findSellerName(sellerId);
  }
}
