package ulaval.glo2003.seller.domain.dto;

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
    this.avgAmount = avgAmount.map(Amount::getValue);
    this.minAmount = minAmount.map(Amount::getValue);
    this.maxAmount = maxAmount.map(Amount::getValue);
    this.items = items;
  }
}
