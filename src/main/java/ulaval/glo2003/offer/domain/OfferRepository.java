package ulaval.glo2003.offer.domain;

import java.util.List;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.NotPermittedException;

public interface OfferRepository {
  public void save(Offer offer);

  public Offer findOfferByProductId(UUID productId) throws ItemNotFoundException;

  public List<Offer> findOffersByProductId(UUID productId);

  public Offer findByBuyerUsername(String buyerUsername)
    throws NotPermittedException, ItemNotFoundException;

  public boolean buyerAlreadyMadeAnOfferOnProduct(UUID productId, String buyerUsername);
}
