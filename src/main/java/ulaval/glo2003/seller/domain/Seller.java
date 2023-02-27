package ulaval.glo2003.seller.domain;

<<<<<<< Updated upstream
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.PhoneNumber;
=======
import java.util.UUID;
import ulaval.glo2003.app.domain.Date;
import ulaval.glo2003.app.domain.DateTime;
import ulaval.glo2003.app.domain.Email;
import ulaval.glo2003.app.domain.PhoneNumber;
>>>>>>> Stashed changes

public class Seller {

  private final UUID id;
  private String name;
  private LocalDate birthdate;
  private Email email;
  private PhoneNumber phoneNumber;
  private String bio;
  private final LocalDateTime createdAt;

  public Seller(
    UUID id,
    String name,
    LocalDate birthdate,
    Email email,
    PhoneNumber phoneNumber,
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

  public UUID getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public LocalDate getBirthdate() {
    return birthdate;
  }

  public Email getEmail() {
    return email;
  }

  public PhoneNumber getPhoneNumber() {
    return phoneNumber;
  }

  public String getBio() {
    return bio;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }
}
