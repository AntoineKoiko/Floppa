package ulaval.glo2003.product.domain;

import java.util.UUID;
import ulaval.glo2003.app.domain.Amount;

public class CreateOfferDto {

  public final String message;
  public final Amount amount;
  public final UUID productId;
  public final String buyerUserName;

  public CreateOfferDto(
    String message,
    Amount amount,
    UUID productId,
    String buyerUserName
  ) {
    this.message = message;
    this.amount = amount;
    this.productId = productId;
    this.buyerUserName = buyerUserName;
  }
}
