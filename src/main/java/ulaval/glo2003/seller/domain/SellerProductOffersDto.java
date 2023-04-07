package ulaval.glo2003.seller.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Optional;
import ulaval.glo2003.common.Amount;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SellerProductOffersDto {

  public final int count;
  public final Number avgAmount;
  public final Number minAmount;
  public final Number maxAmount;
  public final List<OfferDto> items;

  public SellerProductOffersDto(
    int count,
    Optional<Amount> avgAmount,
    Optional<Amount> minAmount,
    Optional<Amount> maxAmount,
    List<OfferDto> items
  ) {
    this.count = count;
    this.items = items;

    if (avgAmount.isPresent()) {
      this.avgAmount = avgAmount.get().getValue();
    } else {
      this.avgAmount = null;
    }

    if (minAmount.isPresent()) {
      this.minAmount = minAmount.get().getValue();
    } else {
      this.minAmount = null;
    }

    if (maxAmount.isPresent()) {
      this.maxAmount = maxAmount.get().getValue();
    } else {
      this.maxAmount = null;
    }
  }
}
