package ulaval.glo2003.product.service;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.NotPermittedException;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.PhoneNumber;
import ulaval.glo2003.offer.domain.Offer;
import ulaval.glo2003.offer.domain.SelectedStatus;
import ulaval.glo2003.offer.service.OfferService;
import ulaval.glo2003.product.domain.*;
import ulaval.glo2003.seller.domain.Seller;
import ulaval.glo2003.seller.domain.SellerRepository;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

  private UUID productId = UUID.randomUUID();

  private UUID sellerId = UUID.randomUUID();

  private ProductDto productDto = new ProductDto(
    "Pink hairbrush",
    "Pink and all.",
    new Amount(15.69),
    ProductCategory.BEAUTY,
    sellerId
  );

  private Product product = new Product(
    productId,
    productDto.title,
    productDto.description,
    new Amount(15.69),
    ProductCategory.BEAUTY,
    LocalDateTime.now(),
    SaleStatus.ONGOING,
    sellerId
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
    SelectedStatus.NOTSELECTED,
    LocalDateTime.now()
  );

  private List<Offer> offers = new ArrayList<>();

  @Mock
  private ProductFactory productFactory;

  @Mock
  private SellerRepository sellerRepository;

  @Mock
  private ProductRepository productRepository;

  @Mock
  private ProductDtoMapper productDtoMapper;

  @Mock
  private OfferService offerService;

  @Mock
  private Product productMock;

  @Mock
  private Seller sellerMock;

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
  void givenProductIdAssertThatProductServiceSearchProductSellerAndOffers()
    throws ItemNotFoundException {
    when(productRepository.findById(productId)).thenReturn(productMock);
    when(productMock.getSellerId()).thenReturn(sellerId);
    when(sellerRepository.findById(productDto.sellerId)).thenReturn(seller);
    when(offerService.getProductOffers(productId)).thenReturn(offers);

    productService.fetchProduct(product.getId());

    verify(productRepository, times(1)).findById(product.getId());
    verify(sellerRepository, times(1)).findById(productDto.sellerId);
    verify(offerService, times(1)).getProductOffers(product.getId());
    verify(productMock, times(1)).setOffers(offers);
  }

  @Test
  void givenfilterFetchAllProductReturnListProductDto() throws ItemNotFoundException {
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
  void givenValidCreateOfferDtoAddOfferToProductSetOfferisCall()
    throws ItemNotFoundException, InvalidParameterException, NotPermittedException {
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
    List<Offer> offers = new ArrayList<>();
    when(productRepository.findById(productId)).thenReturn(productMock);
    when(offerService.getProductOffers(productId)).thenReturn(offers);
    when(productMock.hasOfferWithUsername("buyerUserName")).thenReturn(false);
    when(productMock.isPriceAcceptable(amount)).thenReturn(true);

    productService.addOfferToProduct(createOfferDto);

    verify(productRepository, times(1)).findById(productId);
    verify(offerService, times(1)).getProductOffers(productId);
    verify(productMock, times(1)).setOffers(offers);
    verify(offerService, times(1)).createOffer(createOfferDto);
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

    List<Offer> offers = new ArrayList<>();
    product.setSaleStatusToSold();

    when(productRepository.findById(productId)).thenReturn(product);
    when(offerService.getProductOffers(productId)).thenReturn(offers);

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
    List<Offer> offers = new ArrayList<>();
    when(productRepository.findById(productId)).thenReturn(productMock);
    when(offerService.getProductOffers(productId)).thenReturn(offers);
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
    List<Offer> offers = new ArrayList<>();
    when(productRepository.findById(productId)).thenReturn(productMock);
    when(offerService.getProductOffers(productId)).thenReturn(offers);
    when(productMock.hasOfferWithUsername("buyerUserName")).thenReturn(true);

    assertThrows(
      NotPermittedException.class,
      () -> productService.addOfferToProduct(createOfferDto)
    );
  }

  @Test
  void givenOfferWithUnacceptablePriceCreateOfferDtoThrownInvalidParameterException()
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
    List<Offer> offers = new ArrayList<>();
    when(productRepository.findById(productId)).thenReturn(productMock);
    when(offerService.getProductOffers(productId)).thenReturn(offers);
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
    when(sellerRepository.findById(sellerId)).thenReturn(seller);
    when(productRepository.findById(productId)).thenReturn(product);
    when(offerService.getOfferByUsername("Joe", productId)).thenReturn(offer);

    assertEquals(offer.getSelectedStatus(), SelectedStatus.NOTSELECTED);
    assertEquals(product.getSaleStatus(), SaleStatus.ONGOING);

    SellProductDto sellProductDto = new SellProductDto("Joe", productId, sellerId);
    productService.sellProduct(sellProductDto);

    verify(sellerRepository, times(1)).findById(sellerId);
    verify(productRepository, times(1)).findById(productId);
    verify(offerService, times(1)).getOfferByUsername("Joe", productId);
    assertEquals(offer.getSelectedStatus(), SelectedStatus.SELECTED);
  }

  @Test
  void givenValidData_whenSellProduct_expectOfferSaleStatusIsSetToSold()
    throws ItemNotFoundException, NotPermittedException {
    when(sellerRepository.findById(sellerId)).thenReturn(seller);
    when(productRepository.findById(productId)).thenReturn(product);
    when(offerService.getOfferByUsername("Joe", productId)).thenReturn(offer);

    assertEquals(offer.getSelectedStatus(), SelectedStatus.NOTSELECTED);
    assertEquals(product.getSaleStatus(), SaleStatus.ONGOING);

    SellProductDto sellProductDto = new SellProductDto("Joe", productId, sellerId);
    productService.sellProduct(sellProductDto);

    verify(sellerRepository, times(1)).findById(sellerId);
    verify(productRepository, times(1)).findById(productId);
    verify(offerService, times(1)).getOfferByUsername("Joe", productId);
    assertEquals(product.getSaleStatus(), SaleStatus.SOLD);
  }

  @Test
  void givenProductIsSold_whenSellProduct_expectThrowsNotPermittedException()
    throws ItemNotFoundException {
    product.setSaleStatusToSold();
    when(sellerRepository.findById(sellerId)).thenReturn(seller);
    when(productRepository.findById(productId)).thenReturn(product);

    SellProductDto sellProductDto = new SellProductDto("Joe", productId, sellerId);
    assertThrows(
      NotPermittedException.class,
      () -> productService.sellProduct(sellProductDto)
    );
  }
}
