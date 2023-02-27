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
    throws ItemNotFoundException, NotPermittedException, InvalidParameterException {
    Product product = productRepository.findById(createOfferDto.productId);

    if (
      offerRepository.buyerAlreadyMadeAnOfferOnProduct(
        createOfferDto.productId,
        createOfferDto.buyerUserName
      )
    ) {
      throw new NotPermittedException(
        String.format(
          "User %s already made an offer for this product",
          createOfferDto.buyerUserName
        )
      );
    }

    if (product.getSuggestedPrice().getValue() > createOfferDto.amount.getValue()) {
      throw new InvalidParameterException(
        String.format("The amount must be above %f$", createOfferDto.amount.getValue())
      );
    }

    if (createOfferDto.message.length() < 100) {
      throw new InvalidParameterException(
        "Message length must be at least 100 characters long"
      );
    }

    Offer offer = offerFactory.CreateOffer(createOfferDto);
    offerRepository.save(offer);
  }

  public List<Offer> getProductOffers(UUID productId) {
    return offerRepository.findOffersByProductId(productId);
  }
}
