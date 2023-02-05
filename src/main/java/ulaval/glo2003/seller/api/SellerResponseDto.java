package ulaval.glo2003.seller.api;


import ulaval.glo2003.app.domain.Date;
import java.util.UUID;

public class SellerResponseDto {

  public final UUID id;
  public String name;
  public Date birthdate;
  //TODO: use generic type Email
  public String email;
  //TODO: use generic type PhoneNumber
  public String phoneNumber;
  public String bio;
  public final Date createdAt;

  public SellerResponseDto(
          UUID id,
          String name,
          Date birthdate,
          String email,
          String phoneNumber,
          String bio,
          String createdAt
  ) {
    this.id = id;
    this.name = name;
    this.birthdate = birthdate;
    this.email = email;
    this.phoneNumber = phoneNumber;
    this.bio = bio;
    this.createdAt = createdAt;
  }
}
