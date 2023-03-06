package ulaval.glo2003.seller.domain;

import java.util.List;
import java.util.Optional;
import ulaval.glo2003.common.Amount;

public class SellerProductOffersDto {

  public final int count;
  public final Optional<Double> avgAmount;
  public final Optional<Double> minAmount;
  public final Optional<Double> maxAmount;
  public final List<OfferDto> items;

  public SellerProductOffersDto(
    int count,
    Optional<Amount> avgAmount,
    Optional<Amount> minAmount,
    Optional<Amount> maxAmount,
    List<OfferDto> items
  ) {
    this.count = count;
    this.avgAmount = avgAmount.map(Amount::getValue);
    this.minAmount = minAmount.map(Amount::getValue);
    this.maxAmount = maxAmount.map(Amount::getValue);
    this.items = items;
  }
}
