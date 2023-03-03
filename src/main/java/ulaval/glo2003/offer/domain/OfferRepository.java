package ulaval.glo2003.offer.domain;

import java.util.List;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.NotPermittedException;

public interface OfferRepository {
  void save(Offer offer);

  Offer findOfferByProductId(UUID productId) throws ItemNotFoundException;

  List<Offer> findOffersByProductId(UUID productId);
}
