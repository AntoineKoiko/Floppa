package ulaval.glo2003.product.api;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Optional;
import ulaval.glo2003.common.Amount;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductOffersResponseDto {

  public final Integer count;
  public final Number avgAmount;

  public ProductOffersResponseDto(Integer count, Optional<Amount> avgAmount) {
    this.count = count;
    if (avgAmount.isPresent()) {
      this.avgAmount = avgAmount.get().getValue();
    } else {
      this.avgAmount = null;
    }
  }
}
