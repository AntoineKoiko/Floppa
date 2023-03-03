package ulaval.glo2003.product.domain.dto;

import java.util.Date;
import ulaval.glo2003.product.api.response.ProductOffersResponseDto;
import ulaval.glo2003.product.domain.ProductCategory;

public class GetProductResponseDto {

  public String id;
  public Date createdAt;
  public String title;
  public String description;
  public double suggestedPrice;
  public ProductCategory category;
  public ProductSellerDto seller;
  public ProductOffersResponseDto offers;

  public GetProductResponseDto(
    String id,
    Date createdAt,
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
