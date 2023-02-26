package ulaval.glo2003.seller.domain;

import java.util.Date;
import ulaval.glo2003.app.domain.DateTime;
import ulaval.glo2003.common.Amount;

public class OfferDto {

  public String username;
  public DateTime createdAt;
  public Amount amount;
  public String message;

  public OfferDto(String username, DateTime createdAt, Amount amount, String message) {
    this.username = username;
    this.createdAt = createdAt;
    this.amount = amount;
    this.message = message;
  }
}
