package ulaval.glo2003.product.api;

import java.util.Optional;
import ulaval.glo2003.app.domain.Amount;

public class ProductOffersResponseDto {

  public final Integer count;
  public final Optional<Amount> avgAmount;

  public ProductOffersResponseDto(Integer count, Optional<Amount> avgAmount) {
    this.count = count;
    this.avgAmount = avgAmount;
  }
}
