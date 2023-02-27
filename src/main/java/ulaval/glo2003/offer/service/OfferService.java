package ulaval.glo2003.offer.service;

import java.util.List;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.NotPermittedException;
import ulaval.glo2003.offer.domain.Offer;
import ulaval.glo2003.offer.domain.OfferFactory;
import ulaval.glo2003.offer.domain.OfferRepository;
import ulaval.glo2003.product.domain.*;

public class OfferService {

  private final OfferRepository offerRepository;
  private final OfferFactory offerFactory;

  public OfferService(OfferRepository offerRepository, OfferFactory offerFactory) {
    this.offerRepository = offerRepository;
    this.offerFactory = offerFactory;
  }

  public void createOffer(CreateOfferDto createOfferDto) {
    Offer offer = offerFactory.CreateOffer(createOfferDto);
    offerRepository.save(offer);
  }

  public List<Offer> getProductOffers(UUID productId) {
    return offerRepository.findOffersByProductId(productId);
  }
}
