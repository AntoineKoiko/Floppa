package ulaval.glo2003.offer.domain;

import java.time.LocalDateTime;
import java.util.UUID;
import ulaval.glo2003.common.Amount;

public class Offer {

  private String message;
  private Amount amount;
  private final UUID productId;
  private final String buyerUserName;
  private final LocalDateTime createdAt;

  public Offer(
    String message,
    Amount amount,
    UUID productId,
    String buyerUserName,
    LocalDateTime createdAt
  ) {
    this.amount = amount;
    this.message = message;
    this.productId = productId;
    this.buyerUserName = buyerUserName;
    this.createdAt = createdAt;
  }

  public String getMessage() {
    return message;
  }

  public UUID getProductId() {
    return productId;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public String getBuyerUserName() {
    return buyerUserName;
  }

  public Amount getAmount() {
    return amount;
  }

  public void setAmount(Amount amount) {
    this.amount = amount;
  }

  public void setMessage(String message) {
    this.message = message;
  }
}
