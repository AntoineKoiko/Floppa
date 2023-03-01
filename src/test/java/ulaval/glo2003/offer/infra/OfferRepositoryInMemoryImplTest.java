package ulaval.glo2003.offer.infra;

import static com.google.common.truth.Truth.assertThat;
import static org.junit.Assert.assertThrows;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.offer.domain.Offer;

class OfferRepositoryInMemoryImplTest {

  private OfferRepositoryInMemoryImpl repository;
  private Offer offerA;
  private Offer offerB;
  private UUID productId;

  @BeforeEach
  void setUp() {
    repository = new OfferRepositoryInMemoryImpl(new ArrayList<>());
    String offerMessage =
      "Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard";
    productId = UUID.randomUUID();

    offerA =
      new Offer(offerMessage, new Amount(2), productId, "Joe", LocalDateTime.now());
    offerB =
      new Offer(offerMessage, new Amount(4), productId, "Jane", LocalDateTime.now());
  }

  @Test
  void returnOfferWhenInRepository() throws ItemNotFoundException {
    repository.save(offerA);

    Offer foundOffer = repository.findOfferByProductId(productId);

    assertThat(foundOffer.getProductId()).isEqualTo(productId);
  }

  @Test
  void throwsItemNotFoundExceptionWhenOfferNotInRepository() {
    assertThrows(
      ItemNotFoundException.class,
      () -> repository.findOfferByProductId(productId)
    );
  }

  @Test
  void returnAllOffersInRepositoryGivenProductId() {
    repository.save(offerA);
    repository.save(offerB);

    List<Offer> foundOffers = repository.findOffersByProductId(productId);

    assertThat(foundOffers.get(0)).isEqualTo(offerA);
    assertThat(foundOffers.get(1)).isEqualTo(offerB);
  }
}
