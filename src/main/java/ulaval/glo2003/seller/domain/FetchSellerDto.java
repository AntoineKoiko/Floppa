package ulaval.glo2003.seller.domain;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import ulaval.glo2003.product.domain.ProductDto;

public class FetchSellerDto {

  public final UUID id;
  public final String name;
  public final Date birthdate;
  public final String email;
  public final String phoneNumber;
  public final String bio;
  public final LocalDateTime createdAt;
  public final List<ProductDto> products;

  public FetchSellerDto(
    UUID id,
    String name,
    Date birthdate,
    String email,
    String phoneNumber,
    String bio,
    LocalDateTime createdAt,
    List<ProductDto> products
  ) {
    this.id = id;
    this.name = name;
    this.birthdate = birthdate;
    this.email = email;
    this.phoneNumber = phoneNumber;
    this.bio = bio;
    this.createdAt = createdAt;
    this.products = products;
  }
}
