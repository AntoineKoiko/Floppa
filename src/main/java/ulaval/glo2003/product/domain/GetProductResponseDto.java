package ulaval.glo2003.product.domain;

import java.time.LocalDateTime;
import java.util.Date;
import ulaval.glo2003.product.api.ProductOffersResponseDto;

public class GetProductResponseDto {

  public final String id;
  public final String createdAt;
  public final String title;
  public final String description;
  public final double suggestedPrice;
  public final ProductCategory category;
  public final SaleStatus saleStatus;
  public final ProductSellerDto seller;
  public final ProductOffersResponseDto offers;

  public GetProductResponseDto(
    String id,
    LocalDateTime createdAt,
    String title,
    String description,
    double suggestedPrice,
    ProductCategory category,
    SaleStatus saleStatus,
    ProductSellerDto seller,
    ProductOffersResponseDto offers
  ) {
    this.id = id;
    this.createdAt = createdAt.toString();
    this.title = title;
    this.description = description;
    this.suggestedPrice = suggestedPrice;
    this.category = category;
    this.saleStatus = saleStatus;
    this.seller = seller;
    this.offers = offers;
  }
}
