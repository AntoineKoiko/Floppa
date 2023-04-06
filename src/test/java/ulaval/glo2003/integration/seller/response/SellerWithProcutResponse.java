package ulaval.glo2003.integration.seller.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import ulaval.glo2003.common.PhoneNumber;
import ulaval.glo2003.seller.domain.SellerProductDto;

public class SellerWithProcutResponse {

  public String id;
  public String createdAt;
  public String name;
  public String birthdate;
  public String email;
  public String phoneNumber;
  public String bio;
  public Objects[] products;

  public SellerWithProcutResponse() {}

  public SellerWithProcutResponse(
    String id,
    String createdAt,
    String name,
    String birthdate,
    String email,
    String phoneNumber,
    String bio,
    Objects[] products
  ) {
    this.id = id;
    this.name = name;
    this.birthdate = birthdate;
    this.email = email.toString();
    this.phoneNumber = phoneNumber.toString();
    this.bio = bio;
    this.createdAt = createdAt;
    this.products = products;
  }
}
