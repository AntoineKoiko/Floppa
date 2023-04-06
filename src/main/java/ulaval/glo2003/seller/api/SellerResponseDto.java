package ulaval.glo2003.seller.api;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class SellerResponseDto {

  public final UUID id;
  public final String name;
  public final String birthdate;
  public final String email;
  public final String phoneNumber;
  public final String bio;
  public final String createdAt;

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
    this.birthdate = birthdate.toString();
    this.email = email;
    this.phoneNumber = phoneNumber;
    this.bio = bio;
    this.createdAt = createdAt.toString();
  }
}
