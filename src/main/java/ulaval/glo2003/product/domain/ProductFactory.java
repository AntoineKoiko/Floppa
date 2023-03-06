package ulaval.glo2003.product.domain;

import java.time.LocalDateTime;
import java.util.Date;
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
      sellerId
    );
  }

  public Product createProduct(ProductDto productDto) {
    return createProduct(
      productDto.getTitle(),
      productDto.getDescription(),
      productDto.getSuggestedPrice(),
      productDto.getCategory(),
      productDto.getSellerId()
    );
  }
}
