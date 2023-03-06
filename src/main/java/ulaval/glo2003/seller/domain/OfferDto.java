package ulaval.glo2003.seller.domain;

import java.time.LocalDateTime;
import ulaval.glo2003.common.Amount;

public class OfferDto {

  public final String username;
  public final LocalDateTime createdAt;
  public final double amount;
  public final String message;

  public OfferDto(
    String username,
    LocalDateTime createdAt,
    Amount amount,
    String message
  ) {
    this.username = username;
    this.createdAt = createdAt;
    this.amount = amount.getValue();
    this.message = message;
  }
}
