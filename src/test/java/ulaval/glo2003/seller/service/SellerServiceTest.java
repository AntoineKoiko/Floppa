package ulaval.glo2003.seller.service;

import static com.google.common.truth.Truth.assertThat;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.PhoneNumber;
import ulaval.glo2003.offer.domain.OfferFactory;
import ulaval.glo2003.offer.domain.OfferRepository;
import ulaval.glo2003.offer.infra.OfferRepositoryInMemoryImpl;
import ulaval.glo2003.offer.service.OfferService;
import ulaval.glo2003.product.domain.ProductDtoMapper;
import ulaval.glo2003.product.domain.ProductFactory;
import ulaval.glo2003.product.infra.ProductRepositoryInMemoryImpl;
import ulaval.glo2003.product.service.ProductService;
import ulaval.glo2003.seller.domain.*;
import ulaval.glo2003.seller.infra.SellerRepositoryInMemoryImpl;

@ExtendWith(MockitoExtension.class)
class SellerServiceTest {

  private SellerService sellerService;
  private String SELLER_NAME = "Joe";
  private LocalDate SELLER_BIRTHDATE = LocalDate.now();
  private Email SELLER_EMAIL = new Email("test@mail.ca");
  private PhoneNumber SELLER_PHONENUMBER = new PhoneNumber("01112223333");
  private String SELLER_BIO = "A bio";
  private RegisterSellerDto REGISTER_SELLER_DTO = new RegisterSellerDto(
    SELLER_NAME,
    SELLER_BIRTHDATE,
    SELLER_EMAIL,
    SELLER_PHONENUMBER,
    SELLER_BIO
  );
  private Seller seller = new Seller(
    UUID.randomUUID(),
    SELLER_NAME,
    SELLER_BIRTHDATE,
    SELLER_EMAIL,
    SELLER_PHONENUMBER,
    SELLER_BIO,
    LocalDateTime.now()
  );

  @Mock
  SellerRepository sellerRepository;

  @Mock
  OfferRepository offerRepository;

  @Mock
  SellerFactory sellerFactory;

  @Mock
  ProductService productService;

  @Mock
  SellerDtoMapper sellerDtoMapper;

  @BeforeEach
  void setUp() {
    sellerService =
      new SellerService(
        sellerRepository,
        offerRepository,
        sellerFactory,
        productService,
        sellerDtoMapper
      );
    sellerRepository = new SellerRepositoryInMemoryImpl(new ArrayList<>());
    offerRepository = new OfferRepositoryInMemoryImpl(new ArrayList<>());
    sellerFactory = new SellerFactory();
    productService =
      new ProductService(
        new ProductRepositoryInMemoryImpl(new ArrayList<>()),
        sellerRepository,
        new ProductFactory(),
        new ProductDtoMapper(),
        new OfferService(offerRepository, new OfferFactory())
      );
    sellerDtoMapper = new SellerDtoMapper();
  }

  @Test
  void givenRegisterSellerDto_whenRegisterSeller_expectSellerIsSaved()
    throws ItemNotFoundException {
    //when(sellerFactory.createSeller(REGISTER_SELLER_DTO)).thenReturn(seller);
    Seller createdSeller = sellerFactory.createSeller(REGISTER_SELLER_DTO);

    sellerRepository.save(createdSeller);

    Seller foundSeller = sellerRepository.findById(createdSeller.getId());
    assertThat(foundSeller.getId()).isEqualTo(createdSeller.getId());
  }
}
