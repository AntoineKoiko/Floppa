package ulaval.glo2003.offer.domain;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.product.domain.CreateOfferDto;

public class OfferFactory {

  public Offer CreateOffer(
    String message,
    Amount amount,
    UUID productID,
    String buyerUserName
  ) {
    LocalDateTime createDate = LocalDateTime.now();

    return new Offer(message, amount, productID, buyerUserName, createDate);
  }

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
