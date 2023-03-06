package ulaval.glo2003.product.domain;

import java.util.UUID;
import ulaval.glo2003.common.Amount;

public class ProductDto {

  public final String title;
  public final String description;
  public final Amount suggestedPrice;
  public final ProductCategory category;
  public final UUID sellerId;

  public ProductDto(
    String title,
    String description,
    Amount suggestedPrice,
    ProductCategory category,
    UUID sellerId
  ) {
    this.title = title;
    this.description = description;
    this.suggestedPrice = suggestedPrice;
    this.category = category;
    this.sellerId = sellerId;
  }
}
