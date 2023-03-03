package ulaval.glo2003.offer.domain;

import java.time.LocalDateTime;
import ulaval.glo2003.product.domain.dto.CreateOfferDto;

public class OfferFactory {

  public Offer CreateOffer(CreateOfferDto createOfferDto) {
    LocalDateTime createDate = LocalDateTime.now();

    return new Offer(
      createOfferDto.message,
      createOfferDto.amount,
      createOfferDto.productId,
      createOfferDto.buyerUserName,
      createDate
    );
  }
}
