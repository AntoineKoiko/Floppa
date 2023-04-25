package ulaval.glo2003.product.api;

import java.util.List;
import ulaval.glo2003.product.domain.OfferHistoryDto;

public class BuyerOfferHistoryResponse {

  public final List<OfferHistoryDto> offerHistory;

  public BuyerOfferHistoryResponse(List<OfferHistoryDto> offerHistory) {
    this.offerHistory = offerHistory;
  }
}
