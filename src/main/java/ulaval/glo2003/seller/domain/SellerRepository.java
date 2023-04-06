package ulaval.glo2003.seller.domain;

import java.util.List;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;

public interface SellerRepository {
  public void save(Seller seller);

  public List<Seller> fetchAll() throws ItemNotFoundException;

  public Seller findById(UUID id) throws ItemNotFoundException;

  public void deleteAll();
}
