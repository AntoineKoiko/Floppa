package ulaval.glo2003.seller.domain;

import java.util.List;
import java.util.Optional;
import ulaval.glo2003.common.Amount;

public class SellerProductOffersDto {

  public int count;
  public Optional<Amount> avgAmount;
  public Optional<Amount> minAmount;
  public Optional<Amount> maxAmount;
  public List<OfferDto> items;

  public SellerProductOffersDto(
    int count,
    Optional<Amount> avgAmount,
    Optional<Amount> minAmount,
    Optional<Amount> maxAmount,
    List<OfferDto> items
  ) {
    this.count = count;
    this.avgAmount = avgAmount;
    this.minAmount = minAmount;
    this.maxAmount = maxAmount;
    this.items = items;
  }
}
