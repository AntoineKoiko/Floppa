package ulaval.glo2003.product.domain;

import java.time.LocalDateTime;
import java.util.Date;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.product.api.ProductOffersResponseDto;

public class GetProductResponseDto {

  public String id;
  public LocalDateTime createdAt;
  public String title;
  public String description;
  public double suggestedPrice;
  public ProductCategory category;
  public ProductSellerDto seller;
  public ProductOffersResponseDto offers;

  public GetProductResponseDto(
    String id,
    LocalDateTime createdAt,
    String title,
    String description,
    double suggestedPrice,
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
