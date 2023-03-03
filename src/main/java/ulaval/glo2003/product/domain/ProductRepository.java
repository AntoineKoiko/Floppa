package ulaval.glo2003.product.domain;

import java.util.List;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.product.domain.dto.SearchProductFilterDto;

public interface ProductRepository {
  void save(Product product);

  List<Product> fetchAll();

  Product findById(UUID id) throws ItemNotFoundException;

  List<Product> findBySeller(UUID sellerId);

  List<Product> findWithFilters(SearchProductFilterDto filters);
}
