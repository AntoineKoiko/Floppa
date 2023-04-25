package ulaval.glo2003.seller.domain;

import java.util.List;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;

public interface SellerRepository {
  void save(Seller seller);

  List<Seller> fetchAll() throws ItemNotFoundException;

  Seller findById(UUID id) throws ItemNotFoundException;

  String findSellerName(UUID id) throws ItemNotFoundException;

  void deleteAll();
}
