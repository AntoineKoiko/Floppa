package ulaval.glo2003.product.api;

import ulaval.glo2003.app.domain.Amount;
import ulaval.glo2003.app.domain.DateTime;
import ulaval.glo2003.product.domain.ProductCategory;

public class ProductResponseDto {

  public final String id;
  public final DateTime createdAt;
  public final String title;
  public final String description;
  public final Amount SuggestedPrice;
  public final ProductCategory category;
  public final ProductSellerResponseDto seller;
  public final ProductOffersResponseDto offers;

  public ProductResponseDto(
    String id,
    DateTime createdAt,
    String title,
    String description,
    Amount suggestedPrice,
    ProductCategory category,
    ProductSellerResponseDto seller,
    ProductOffersResponseDto offers
  ) {
    this.id = id;
    this.createdAt = createdAt;
    this.title = title;
    this.description = description;
    SuggestedPrice = suggestedPrice;
    this.category = category;
    this.seller = seller;
    this.offers = offers;
  }
}
