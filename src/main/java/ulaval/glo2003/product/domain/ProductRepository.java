package ulaval.glo2003.product.domain;

import java.util.List;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;

public interface ProductRepository {
  public void save(Product product);

  public List<Product> fetchAll() throws ItemNotFoundException;

  public Product findById(UUID id) throws ItemNotFoundException;

  public List<Product> findBySeller(UUID sellerId) throws ItemNotFoundException;

  public List<Product> findWithFilters(SearchProductFilterDto filters);

  public void deleteAll();
}
