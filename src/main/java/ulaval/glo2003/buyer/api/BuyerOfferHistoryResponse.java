package ulaval.glo2003.buyer.api;

import java.util.List;
import ulaval.glo2003.buyer.domain.OfferHistoryDto;

public class BuyerOfferHistoryResponse {

  public final List<OfferHistoryDto> offerHistory;

  public BuyerOfferHistoryResponse(List<OfferHistoryDto> offerHistory) {
    this.offerHistory = offerHistory;
  }
}
