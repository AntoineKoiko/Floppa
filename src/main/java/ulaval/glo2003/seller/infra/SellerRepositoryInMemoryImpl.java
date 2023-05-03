package ulaval.glo2003.seller.infra;

import java.util.List;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.seller.domain.Seller;
import ulaval.glo2003.seller.domain.SellerRepository;

public class SellerRepositoryInMemoryImpl implements SellerRepository {

  private final List<Seller> sellers;

  public SellerRepositoryInMemoryImpl(List<Seller> sellers) {
    this.sellers = sellers;
  }

  @Override
  public void save(Seller seller) {
    if (sellers.contains(seller) == false) {
      sellers.add(seller);
    }
  }

  @Override
  public List<Seller> fetchAll() throws ItemNotFoundException {
    return sellers;
  }

  @Override
  public Seller findById(UUID id) throws ItemNotFoundException {
    return sellers
      .stream()
      .filter(seller -> seller.getId().equals(id))
      .findFirst()
      .orElseThrow(() -> new ItemNotFoundException("Unknown seller"));
  }

  @Override
  public String findSellerName(UUID id) throws ItemNotFoundException {
    Seller foundSeller = sellers
      .stream()
      .filter(seller -> seller.getId().equals(id))
      .findFirst()
      .orElseThrow(() -> new ItemNotFoundException("Unknown seller"));
    return foundSeller.getName();
  }

  @Override
  public void deleteAll() {
    sellers.clear();
  }
}
