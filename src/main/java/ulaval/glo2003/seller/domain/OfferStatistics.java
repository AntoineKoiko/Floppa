package ulaval.glo2003.seller.domain;

import java.util.Optional;
import ulaval.glo2003.common.Amount;

public class OfferStatistics {

  public Optional<Amount> avgAmount;
  public Optional<Amount> minAmount;
  public Optional<Amount> maxAmount;

  public OfferStatistics(
    Optional<Amount> avgAmount,
    Optional<Amount> minAmount,
    Optional<Amount> maxAmount
  ) {
    this.avgAmount = avgAmount;
    this.minAmount = minAmount;
    this.maxAmount = maxAmount;
  }
}
