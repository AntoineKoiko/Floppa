package ulaval.glo2003.product.domain;

import java.util.List;
import java.util.UUID;

public interface ProductRepository {
  public void saveProduct(Product product);

  public void saveOffer(Offer offer);

  public List<Product> fetchAll();

  public Product findById(UUID id);

  public List<ProductDto> findBySeller(UUID sellerId);
}
