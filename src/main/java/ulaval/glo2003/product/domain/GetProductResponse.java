package ulaval.glo2003.product.domain;

import java.util.Date;
import ulaval.glo2003.app.domain.DateTime;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.product.api.ProductOffersResponseDto;

public class GetProductResponse {

  public String id;
  public Date createdAt;
  public String title;
  public String description;
  public Amount suggestedPrice;
  public ProductCategory category;
  public ProductSellerDto seller;
  public ProductOffersResponseDto offers;

  public GetProductResponse(
    String id,
    Date createdAt,
    String title,
    String description,
    Amount suggestedPrice,
    ProductCategory category,
    ProductSellerDto seller,
    ProductOffersResponseDto offers
  ) {
    this.id = id;
    this.createdAt = createdAt;
    this.title = title;
    this.description = description;
    this.suggestedPrice = suggestedPrice;
    this.category = category;
    this.seller = seller;
    this.offers = offers;
  }
}
