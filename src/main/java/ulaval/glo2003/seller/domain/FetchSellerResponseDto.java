package ulaval.glo2003.seller.domain;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import ulaval.glo2003.app.domain.DateTime;
import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.PhoneNumber;

public class FetchSellerResponseDto {

  public final UUID id;
  public final DateTime createdAt;
  public String name;
  public LocalDate birthdate;
  public Email email;
  public PhoneNumber phoneNumber;
  public String bio;
  public List<SellerProductDto> products;

  public FetchSellerResponseDto(
    UUID id,
    DateTime createdAt,
    String name,
    LocalDate birthdate,
    Email email,
    PhoneNumber phoneNumber,
    String bio,
    List<SellerProductDto> products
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
