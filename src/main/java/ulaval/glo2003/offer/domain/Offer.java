package ulaval.glo2003.offer.domain;

import java.time.LocalDateTime;
import java.util.UUID;
import ulaval.glo2003.common.Amount;

public class Offer {

  private String message;
  private Amount amount;
  private final UUID productId;
  private final String buyerUserName;
  private SelectedStatus selectedStatus;
  private final LocalDateTime createdAt;

  public Offer(
    String message,
    Amount amount,
    UUID productId,
    String buyerUserName,
    SelectedStatus selectedStatus,
    LocalDateTime createdAt
  ) {
    this.amount = amount;
    this.message = message;
    this.productId = productId;
    this.buyerUserName = buyerUserName;
    this.selectedStatus = selectedStatus;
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

  public SelectedStatus getSelectedStatus() {
    return selectedStatus;
  }

  public void setSelectedStatus(SelectedStatus selectedStatus) {
    this.selectedStatus = selectedStatus;
  }
}
