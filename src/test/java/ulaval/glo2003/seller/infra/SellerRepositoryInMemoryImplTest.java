package ulaval.glo2003.seller.infra;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.PhoneNumber;
import ulaval.glo2003.seller.domain.Seller;
import ulaval.glo2003.seller.domain.SellerRepository;

class SellerRepositoryInMemoryImplTest {

  private SellerRepository sellerRepositoryInMemoryImpl;
  private List<Seller> sellers;

  @BeforeEach
  public void setUp() {
    sellers = new ArrayList<>();
    sellerRepositoryInMemoryImpl = new SellerRepositoryInMemoryImpl(sellers);
  }

  @Test
  public void save_shouldAddSeller() {
    //given
    Seller seller = new Seller(
      UUID.randomUUID(),
      "name",
      LocalDate.now(),
      new Email("email"),
      new PhoneNumber("phone"),
      "bio",
      LocalDateTime.now()
    );

    //when
    sellerRepositoryInMemoryImpl.save(seller);

    //then
    assertTrue(this.sellers.contains(seller));
  }

  @Test
  public void fetchAll_thenGetAllSavedSellers() {
    //given
    Seller seller = new Seller(
      UUID.randomUUID(),
      "name",
      LocalDate.now(),
      new Email("email"),
      new PhoneNumber("phone"),
      "bio",
      LocalDateTime.now()
    );
    sellers.add(seller);
    //when
    List<Seller> fetchedSellers = sellerRepositoryInMemoryImpl.fetchAll();

    //then
    assertEquals(sellers.size(), fetchedSellers.size());
  }

  @Test
  public void fetchById_whenFetchExistingId_thenGetSeller() throws ItemNotFoundException {
    //given
    Seller seller = new Seller(
      UUID.randomUUID(),
      "name",
      LocalDate.now(),
      new Email("email"),
      new PhoneNumber("phone"),
      "bio",
      LocalDateTime.now()
    );
    sellers.add(seller);
    //when
    Seller fetchedSeller = sellerRepositoryInMemoryImpl.findById(seller.getId());

    //then
    assertEquals(seller, fetchedSeller);
  }

  @Test
  public void fetchById_whenFetchUnknown_thenThrowException()
    throws ItemNotFoundException {
    //given

    //when
    Executable fetchSeller = () ->
      sellerRepositoryInMemoryImpl.findById(UUID.randomUUID());

    //then
    assertThrows(ItemNotFoundException.class, fetchSeller);
  }
}
