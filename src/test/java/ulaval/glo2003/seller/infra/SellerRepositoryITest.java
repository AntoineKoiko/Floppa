package ulaval.glo2003.seller.infra;

import static com.google.common.truth.Truth.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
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

public abstract class SellerRepositoryITest {

  protected SellerRepository sellerRepository;

  protected abstract SellerRepository createRepository();

  @BeforeEach
  public void setUp() {
    sellerRepository = createRepository();
  }

  private Seller createSeller() {
    return new Seller(
      UUID.randomUUID(),
      "name",
      LocalDate.now(),
      new Email("email"),
      new PhoneNumber("phone"),
      "bio",
      LocalDateTime.now()
    );
  }

  @Test
  public void save_shouldAddSeller() throws ItemNotFoundException {
    Seller seller = createSeller();

    sellerRepository.save(seller);
    Seller savedSeller = sellerRepository.findById(seller.getId());

    assertThat(seller.getId()).isEqualTo(savedSeller.getId());
  }

  @Test
  public void fetchAll_thenGetAllSavedSellers() throws ItemNotFoundException {
    Seller seller = createSeller();
    sellerRepository.save(seller);

    List<Seller> fetchedSellers = sellerRepository.fetchAll();

    assertTrue(fetchedSellers.contains(seller));
  }

  @Test
  public void fetchById_whenFetchExistingId_thenGetSeller() throws ItemNotFoundException {
    Seller seller = createSeller();
    sellerRepository.save(seller);

    Seller fetchedSeller = sellerRepository.findById(seller.getId());

    assertThat(fetchedSeller).isEqualTo(seller);
  }

  @Test
  public void fetchById_whenFetchUnknownSeller_thenThrowException() {
    Executable fetchSeller = () -> sellerRepository.findById(UUID.randomUUID());

    assertThrows(ItemNotFoundException.class, fetchSeller);
  }

  @Test
  public void fetchBySellerName_whenFetchKnownSeller_thenSellerIsFound()
    throws ItemNotFoundException {
    Seller seller = createSeller();
    sellerRepository.save(seller);

    String fetchedSellerName = sellerRepository.findSellerName(seller.getId());

    assertThat(fetchedSellerName).isEqualTo(seller.getName());
  }

  @Test
  public void fetchBySellerName_whenFetchUnknownSeller_thenThrowException() {
    Executable fetchSeller = () -> sellerRepository.findSellerName(UUID.randomUUID());

    assertThrows(ItemNotFoundException.class, fetchSeller);
  }
}
