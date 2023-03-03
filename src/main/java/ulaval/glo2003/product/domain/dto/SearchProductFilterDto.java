package ulaval.glo2003.product.domain.dto;

import java.util.Optional;
import java.util.UUID;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.product.domain.ProductCategory;

public class SearchProductFilterDto {

  public final Optional<UUID> sellerId;
  public final Optional<String> title;
  public final Optional<ProductCategory> category;
  public final Optional<Amount> minimumPrice;
  public final Optional<Amount> maximumPrice;

  public SearchProductFilterDto(
    Optional<UUID> sellerId,
    Optional<String> title,
    Optional<ProductCategory> category,
    Optional<Amount> minimumPrice,
    Optional<Amount> maximumPrice
  ) {
    this.sellerId = sellerId;
    this.title = title;
    this.category = category;
    this.minimumPrice = minimumPrice;
    this.maximumPrice = maximumPrice;
  }
}
