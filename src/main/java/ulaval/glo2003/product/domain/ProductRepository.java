package ulaval.glo2003.product.domain;

import java.util.List;
import java.util.UUID;

public interface ProductRepository {
  public void save(Product product);

  public void save(Offer offer);

  public List<Product> fetchAll();

  public Product findById(UUID id);

  public List<ProductDto> findBySeller(UUID sellerId);
}
