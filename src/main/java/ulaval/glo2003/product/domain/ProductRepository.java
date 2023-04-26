package ulaval.glo2003.product.domain;

import java.util.List;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;

public interface ProductRepository {
  void save(Product product);

  List<Product> fetchAll() throws ItemNotFoundException;

  Product findById(UUID id) throws ItemNotFoundException;

  List<Product> findBySeller(UUID sellerId) throws ItemNotFoundException;

  List<Product> findWithFilters(SearchProductFilterDto filters);

  List<Product> findByBuyer(String username) throws ItemNotFoundException;

  void deleteAll();
}
