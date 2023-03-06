package ulaval.glo2003.seller.domain;

import java.time.LocalDateTime;
import java.util.Date;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.product.domain.ProductCategory;

public class SellerProductDto {

  public final String id;
  public final LocalDateTime createdAt;
  public final String title;
  public final String description;
  public final double suggestedPrice;
  public final ProductCategory category;
  public final SellerProductOffersDto offers;

  public SellerProductDto(
    String id,
    LocalDateTime createdAt,
    String title,
    String description,
    Amount suggestedPrice,
    ProductCategory category,
    SellerProductOffersDto offers
  ) {
    this.id = id;
    this.createdAt = createdAt;
    this.title = title;
    this.description = description;
    this.suggestedPrice = suggestedPrice.getValue();
    this.category = category;
    this.offers = offers;
  }
}
