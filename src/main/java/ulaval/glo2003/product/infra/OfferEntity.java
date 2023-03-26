package ulaval.glo2003.product.infra;

import dev.morphia.annotations.Entity;
import ulaval.glo2003.offer.domain.Offer;

@Entity("Offers")
public class OfferEntity {

  private String message;
  private double amount;
  private String productId;
  private String buyerUserName;
  private String selectedStatus;
  private String createdAt;

  public OfferEntity() {}

  public OfferEntity(
    String message,
    double amount,
    String productId,
    String buyerUserName,
    String selectedStatus,
    String createdAt
  ) {
    this.message = message;
    this.amount = amount;
    this.productId = productId;
    this.buyerUserName = buyerUserName;
    this.selectedStatus = selectedStatus;
    this.createdAt = createdAt;
  }

  public String getMessage() {
    return message;
  }

  public double getAmount() {
    return amount;
  }

  public String getProductId() {
    return productId;
  }

  public String getBuyerUserName() {
    return buyerUserName;
  }

  public String getSelectedStatus() {
    return selectedStatus;
  }

  public String getCreatedAt() {
    return createdAt;
  }
}
