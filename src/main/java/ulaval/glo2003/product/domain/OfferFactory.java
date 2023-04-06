package ulaval.glo2003.product.domain;

import java.time.LocalDateTime;

public class OfferFactory {

  public Offer CreateOffer(CreateOfferDto createOfferDto) {
    LocalDateTime createDate = LocalDateTime.now();

    return new Offer(
      createOfferDto.message,
      createOfferDto.amount,
      createOfferDto.productId,
      createOfferDto.buyerUserName,
      SelectedStatus.notselected,
      createDate
    );
  }
}
