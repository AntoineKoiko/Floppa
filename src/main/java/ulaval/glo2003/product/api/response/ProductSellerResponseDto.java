package ulaval.glo2003.product.api.response;

import java.util.UUID;

public class ProductSellerResponseDto {

  public final UUID id;
  public final String name;

  public ProductSellerResponseDto(UUID id, String name) {
    this.id = id;
    this.name = name;
  }
}
