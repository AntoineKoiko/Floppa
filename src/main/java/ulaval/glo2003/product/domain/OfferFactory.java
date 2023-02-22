package ulaval.glo2003.product.domain;

import java.util.Date;
import java.util.UUID;
import ulaval.glo2003.app.domain.Amount;
import ulaval.glo2003.app.domain.DateTime;

public class OfferFactory {

  public Offer CreateOffer(
    String message,
    Amount amount,
    UUID productID,
    String buyerUserName
  ) {
    DateTime createdat = new DateTime(new Date().toString());
    return new Offer(message, amount, productID, buyerUserName, createdat);
  }
  //TODO : Public Offer CreateOffer(OfferDto OfferDto)
}
