package ulaval.glo2003.product.domain;

import java.util.Date;
import java.util.UUID;

public class ProductFactory {

  //TODO: replace with DTO
  public Product createProduct(
    String tittle,
    String description,
    Number suggestedPrice,
    String category,
    UUID sellerId
  ) {
    UUID id = UUID.randomUUID();
    Date creationDate = new Date();
    return new Product(
      id,
      tittle,
      description,
      suggestedPrice,
      category,
      sellerId,
      creationDate
    );
  }
}
