package ulaval.glo2003.product.domain;

import java.util.Date;
import java.util.UUID;
import ulaval.glo2003.app.domain.DateTime;
import ulaval.glo2003.common.Amount;

public class OfferFactory {

  public Offer CreateOffer(
    String message,
    Amount amount,
    UUID productID,
    String buyerUserName
  ) {
    DateTime createDate = new DateTime(new Date().toString());
    return new Offer(message, amount, productID, buyerUserName, createDate);
  }

  //TODO : Public Offer CreateOffer(OfferDto OfferDto)
  public Offer CreateOffer(CreateOfferDto createOfferDto) {
    DateTime createDate = new DateTime(new Date().toString());

    return new Offer(
      createOfferDto.message,
      createOfferDto.amount,
      createOfferDto.productId,
      createOfferDto.buyerUserName,
      createDate
    );
  }
}
