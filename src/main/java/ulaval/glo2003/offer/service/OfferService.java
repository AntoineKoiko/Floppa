package ulaval.glo2003.offer.service;

import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.NotPermittedException;
import ulaval.glo2003.offer.domain.Offer;
import ulaval.glo2003.offer.domain.OfferFactory;
import ulaval.glo2003.offer.domain.OfferRepository;
import ulaval.glo2003.product.domain.*;

public class OfferService {

  private final ProductRepository productRepository;
  private final OfferRepository offerRepository;
  private final OfferFactory offerFactory;

  public OfferService(
    ProductRepository productRepository,
    OfferRepository offerRepository,
    OfferFactory offerFactory
  ) {
    this.productRepository = productRepository;
    this.offerRepository = offerRepository;
    this.offerFactory = offerFactory;
  }

  public void saveOffer(CreateOfferDto createOfferDto)
    throws ItemNotFoundException, NotPermittedException {
    productRepository.findById(createOfferDto.productId);
    offerRepository.findByBuyerUsername(createOfferDto.buyerUserName);

    Offer offer = offerFactory.CreateOffer(createOfferDto);
    offerRepository.save(offer);
  }
}
