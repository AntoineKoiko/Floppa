package ulaval.glo2003.seller.api;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class SellerResponseDto {

  public final UUID id;
  public String name;
  public LocalDate birthdate;
  //TODO: use generic type Email
  public String email;
  //TODO: use generic type PhoneNumber
  public String phoneNumber;
  public String bio;
  public final LocalDateTime createdAt;

  public SellerResponseDto(
    UUID id,
    String name,
    LocalDate birthdate,
    String email,
    String phoneNumber,
    String bio,
    LocalDateTime createdAt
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
