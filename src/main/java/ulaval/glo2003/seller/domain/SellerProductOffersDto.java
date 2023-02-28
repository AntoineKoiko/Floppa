package ulaval.glo2003.seller.domain;

import java.util.List;
import java.util.Optional;
import ulaval.glo2003.common.Amount;

public class SellerProductOffersDto {

  public int count;
  public Optional<Double> avgAmount;
  public Optional<Double> minAmount;
  public Optional<Double> maxAmount;
  public List<OfferDto> items;

  public SellerProductOffersDto(
    int count,
    Optional<Amount> avgAmount,
    Optional<Amount> minAmount,
    Optional<Amount> maxAmount,
    List<OfferDto> items
  ) {
    this.count = count;
    this.avgAmount =
      avgAmount.isPresent() ? Optional.of(avgAmount.get().getValue()) : Optional.empty();
    this.minAmount =
      minAmount.isPresent() ? Optional.of(minAmount.get().getValue()) : Optional.empty();
    this.maxAmount =
      maxAmount.isPresent() ? Optional.of(maxAmount.get().getValue()) : Optional.empty();
    this.items = items;
  }
}
