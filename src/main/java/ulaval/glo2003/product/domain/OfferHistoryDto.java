package ulaval.glo2003.product.domain;

import java.time.LocalDateTime;

public class OfferHistoryDto {

  public final String productName;
  public final String sellerName;
  public final double offeredPrice;
  public final String createdAt;
  public final String selectedStatus;

  public OfferHistoryDto(
    String productName,
    String sellerName,
    double offeredPrice,
    String createdAt,
    String selectedStatus
  ) {
    this.productName = productName;
    this.sellerName = sellerName;
    this.offeredPrice = offeredPrice;
    this.createdAt = createdAt;
    this.selectedStatus = selectedStatus;
  }
}
