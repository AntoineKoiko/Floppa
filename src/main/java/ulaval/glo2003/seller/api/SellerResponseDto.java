package ulaval.glo2003.seller.api;

<<<<<<< Updated upstream
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
=======
import java.util.UUID;
import ulaval.glo2003.app.domain.Date;
import ulaval.glo2003.app.domain.DateTime;
>>>>>>> Stashed changes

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
<<<<<<< Updated upstream
    LocalDate birthdate,
    String email,
    String phoneNumber,
    String bio,
    LocalDateTime createdAt
=======
    Date birthdate,
    String email,
    String phoneNumber,
    String bio,
    DateTime createdAt
>>>>>>> Stashed changes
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
