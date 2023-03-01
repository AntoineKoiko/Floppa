package ulaval.glo2003.offer.infra;

import static com.google.common.truth.Truth.assertThat;

import java.time.LocalDateTime;
import java.util.ArrayList;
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
  private UUID idOfferA;
  private UUID idOfferB;

  @BeforeEach
  void setUp() {
    repository = new OfferRepositoryInMemoryImpl(new ArrayList<>());
    String offerMessage =
      "Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard";

    offerA =
      new Offer(
        offerMessage,
        new Amount(2),
        UUID.randomUUID(),
        "Joe",
        LocalDateTime.now()
      );
    offerB =
      new Offer(
        offerMessage,
        new Amount(4),
        UUID.randomUUID(),
        "Jane",
        LocalDateTime.now()
      );

    idOfferA = offerA.getProductId();
    idOfferB = offerB.getProductId();
  }

  @Test
  void returnOfferWhenInRepository() throws ItemNotFoundException {
    repository.save(offerA);

    Offer foundOffer = repository.findOfferByProductId(idOfferA);

    assertThat(foundOffer.getProductId()).isEqualTo(idOfferA);
  }

  @Test
  void findOfferByProductId() {}

  @Test
  void findOffersByProductId() {}
}
