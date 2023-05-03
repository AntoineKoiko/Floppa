package ulaval.glo2003.seller.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;
import java.util.Optional;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.product.domain.ProductCategory;
import ulaval.glo2003.product.domain.SaleStatus;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SellerProductDto {

  public final String id;
  public final String createdAt;
  public final String title;
  public final String description;
  public final double suggestedPrice;
  public final ProductCategory category;
  public final SaleStatus saleStatus;
  public final SelectedOfferDto selectedOffer;
  public final SellerProductOffersDto offers;

  public SellerProductDto(
    String id,
    LocalDateTime createdAt,
    String title,
    String description,
    Amount suggestedPrice,
    ProductCategory category,
    SaleStatus saleStatus,
    Optional<SelectedOfferDto> selectedOffer,
    SellerProductOffersDto offers
  ) {
    this.id = id;
    this.createdAt = createdAt.toString();
    this.title = title;
    this.description = description;
    this.suggestedPrice = suggestedPrice.getValue();
    this.category = category;
    this.saleStatus = saleStatus;
    this.offers = offers;

    if (selectedOffer.isPresent()) {
      this.selectedOffer = selectedOffer.get();
    } else {
      this.selectedOffer = null;
    }
  }
}
