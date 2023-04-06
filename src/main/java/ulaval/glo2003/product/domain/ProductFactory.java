package ulaval.glo2003.product.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;
import ulaval.glo2003.common.Amount;

public class ProductFactory {

  public Product createProduct(
    String title,
    String description,
    Amount suggestedPrice,
    ProductCategory category,
    UUID sellerId
  ) {
    UUID id = UUID.randomUUID();
    LocalDateTime creationDate = LocalDateTime.now();
    return new Product(
      id,
      title,
      description,
      suggestedPrice,
      category,
      creationDate,
      SaleStatus.ongoing,
      sellerId,
      new ArrayList<>()
    );
  }

  public Product createProduct(ProductDto productDto) {
    return createProduct(
      productDto.title,
      productDto.description,
      productDto.suggestedPrice,
      productDto.category,
      productDto.sellerId
    );
  }
}
