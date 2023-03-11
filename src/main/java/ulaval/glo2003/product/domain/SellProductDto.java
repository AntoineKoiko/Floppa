package ulaval.glo2003.product.domain;

import java.util.UUID;

public class SellProductDto {

  public String username;
  public UUID sellerId;
  public UUID productId;

  public SellProductDto(String username, UUID productId, UUID sellerId) {
    this.username = username;
    this.sellerId = sellerId;
    this.productId = productId;
  }
}
