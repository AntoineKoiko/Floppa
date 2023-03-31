package ulaval.glo2003.seller.service;

import static com.google.common.truth.Truth.assertThat;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.PhoneNumber;
import ulaval.glo2003.product.service.ProductService;
import ulaval.glo2003.seller.domain.*;

@ExtendWith(MockitoExtension.class)
class SellerServiceTest {

  private UUID SELLER_ID = UUID.randomUUID();
  private RegisterSellerDto REGISTER_SELLER_DTO = new RegisterSellerDto(
    "Joe",
    LocalDate.now(),
    new Email("test@mail.ca"),
    new PhoneNumber("01112223333"),
    "A bio"
  );
  private Seller seller = new Seller(
    SELLER_ID,
    "Joe",
    LocalDate.now(),
    new Email("test@mail.ca"),
    new PhoneNumber("01112223333"),
    "A bio",
    LocalDateTime.now()
  );

  @Mock
  private SellerRepository sellerRepository;

  @Mock
  private SellerFactory sellerFactory;

  @Mock
  private ProductService productService;

  @Mock
  private SellerDtoMapper sellerDtoMapper;

  @InjectMocks
  private SellerService sellerService;

  @Test
  void givenSellerId_whenRegisterSeller_expectSellerIsSaved() {
    when(sellerFactory.createSeller(REGISTER_SELLER_DTO)).thenReturn(seller);

    sellerService.registerSeller(REGISTER_SELLER_DTO);

    verify(sellerRepository, times(1)).save(seller);
  }

  @Test
  void givenSellerId_whenFetchSeller_expectSellerProductIsFetched()
    throws ItemNotFoundException {
    when(sellerRepository.findById(SELLER_ID)).thenReturn(seller);

    sellerService.fetchSeller(seller.getId());

    verify(productService, times(1)).fetchSellerProduct(seller.getId());
  }

  @Test
  void whenFetchAllSeller_expectSellersAreFetched() throws ItemNotFoundException {
    sellerService.fetchAllSellers();

    verify(sellerRepository, times(1)).fetchAll();
  }
}
