package ulaval.glo2003.product.service;

import java.util.List;
import java.util.UUID;
import ulaval.glo2003.product.domain.Product;
import ulaval.glo2003.product.domain.ProductDto;
import ulaval.glo2003.product.domain.ProductRepository;

public class ProductService {

  private final ProductRepository productRepository;

  public ProductService(ProductRepository productRepository) {
    this.productRepository = productRepository;
  }

  public List<ProductDto> fetchSellerProduct(UUID sellerId) {
    return productRepository.findBySeller(sellerId);
  }
}
