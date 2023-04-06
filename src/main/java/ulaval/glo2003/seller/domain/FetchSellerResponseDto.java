package ulaval.glo2003.seller.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import ulaval.glo2003.common.PhoneNumber;

public class FetchSellerResponseDto {

  public final UUID id;
  public final String createdAt;
  public String name;
  public String birthdate;
  public String email;
  public String phoneNumber;
  public String bio;
  public List<SellerProductDto> products;

  public FetchSellerResponseDto(
    UUID id,
    LocalDateTime createdAt,
    String name,
    LocalDate birthdate,
    String email,
    PhoneNumber phoneNumber,
    String bio,
    List<SellerProductDto> products
  ) {
    this.id = id;
    this.name = name;
    this.birthdate = birthdate.toString();
    this.email = email.toString();
    this.phoneNumber = phoneNumber.toString();
    this.bio = bio;
    this.createdAt = createdAt.toString();
    this.products = products;
  }

  public UUID getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }
}
