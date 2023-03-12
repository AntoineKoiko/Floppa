package ulaval.glo2003.offer.domain;

import com.fasterxml.jackson.databind.deser.std.StackTraceElementDeserializer;
import java.time.LocalDateTime;
import ulaval.glo2003.product.domain.CreateOfferDto;

public class OfferFactory {

  public Offer CreateOffer(CreateOfferDto createOfferDto) {
    LocalDateTime createDate = LocalDateTime.now();

    return new Offer(
      createOfferDto.message,
      createOfferDto.amount,
      createOfferDto.productId,
      createOfferDto.buyerUserName,
      SelectedStatus.NOTSELECTED,
      createDate
    );
  }
}
