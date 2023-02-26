package ulaval.glo2003.offer.infra;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.NotPermittedException;
import ulaval.glo2003.offer.domain.Offer;
import ulaval.glo2003.offer.domain.OfferRepository;

public class OfferRepositoryInMemoryImpl implements OfferRepository {

  private final List<Offer> offers;

  public OfferRepositoryInMemoryImpl(List<Offer> offers) {
    this.offers = offers;
  }

  @Override
  public void save(Offer offer) {
    offers.add(offer);
  }

  @Override
  public Offer findOfferByProductId(UUID productId) throws ItemNotFoundException {
    return offers
      .stream()
      .filter(offer -> offer.getProductId().equals(productId))
      .findFirst()
      .orElseThrow(() ->
        new ItemNotFoundException("Offer is not linked to an existing product")
      );
  }

  @Override
  public List<Offer> findOffersByProductId(UUID productId) {
    return offers
      .stream()
      .filter(offer -> offer.getProductId().equals(productId))
      .collect(Collectors.toList());
  }

  @Override
  public Offer findByBuyerUsername(String buyerUsername) throws ItemNotFoundException {
    return offers
      .stream()
      .filter(offer -> offer.getBuyerUserName().equals(buyerUsername))
      .findFirst()
      .orElseThrow(() ->
        new ItemNotFoundException(
          String.format("%s has not made any offer", buyerUsername)
        )
      );
  }

  @Override
  public boolean buyerAlreadyMadeAnOfferOnProduct(UUID productId, String buyerUsername) {
    return offers
      .stream()
      .anyMatch(offer ->
        offer.getProductId().equals(productId) &&
        offer.getBuyerUserName().equals(buyerUsername)
      );
  }
}
