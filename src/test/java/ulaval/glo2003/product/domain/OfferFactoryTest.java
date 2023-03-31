package ulaval.glo2003.product.domain;

import static com.google.common.truth.Truth.assertThat;

import java.time.LocalDateTime;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.product.domain.CreateOfferDto;
import ulaval.glo2003.product.domain.Offer;
import ulaval.glo2003.product.domain.OfferFactory;

class OfferFactoryTest {

  private OfferFactory offerFactory;

  @BeforeEach
  void setUp() {
    offerFactory = new OfferFactory();
  }

  @Test
  void canCreateOfferFromCreateOfferDto() {
    CreateOfferDto createOfferDto = new CreateOfferDto(
      "A message",
      new Amount(2),
      UUID.randomUUID(),
      "Joe"
    );

    LocalDateTime dateBeforeCreation = LocalDateTime.now().minusSeconds(1);

    Offer createdOffer = offerFactory.CreateOffer(createOfferDto);

    LocalDateTime dateAfterCreation = LocalDateTime.now().plusSeconds(1);

    assertThat(createdOffer.getMessage()).isEqualTo(createOfferDto.message);
    assertThat(createdOffer.getAmount()).isEqualTo(createOfferDto.amount);
    assertThat(createdOffer.getProductId()).isEqualTo(createOfferDto.productId);
    assertThat(createdOffer.getBuyerUserName()).isEqualTo(createOfferDto.buyerUserName);
    assertThat(createdOffer.getCreatedAt()).isGreaterThan(dateBeforeCreation);
    assertThat(createdOffer.getCreatedAt()).isLessThan(dateAfterCreation);
  }
}
