package ulaval.glo2003.seller.domain;

import java.time.LocalDateTime;
import java.util.Optional;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.product.domain.ProductCategory;
import ulaval.glo2003.product.domain.SaleStatus;

public class SellerProductDto {

  public final String id;
  public final LocalDateTime createdAt;
  public final String title;
  public final String description;
  public final double suggestedPrice;
  public final ProductCategory category;
  public final SaleStatus saleStatus;
  public final Optional<SelectedOfferDto> selectedOfferDto;
  public final SellerProductOffersDto offers;

  public SellerProductDto(
    String id,
    LocalDateTime createdAt,
    String title,
    String description,
    Amount suggestedPrice,
    ProductCategory category,
    SaleStatus saleStatus,
    Optional<SelectedOfferDto> selectedOfferDto,
    SellerProductOffersDto offers
  ) {
    this.id = id;
    this.createdAt = createdAt;
    this.title = title;
    this.description = description;
    this.suggestedPrice = suggestedPrice.getValue();
    this.category = category;
    this.saleStatus = saleStatus;
    this.selectedOfferDto = selectedOfferDto;
    this.offers = offers;
  }
}
