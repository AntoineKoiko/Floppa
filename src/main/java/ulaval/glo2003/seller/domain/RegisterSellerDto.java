package ulaval.glo2003.seller.domain;

<<<<<<< Updated upstream
import java.time.LocalDate;
import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.PhoneNumber;
=======
import ulaval.glo2003.app.domain.Date;
import ulaval.glo2003.app.domain.Email;
import ulaval.glo2003.app.domain.PhoneNumber;
>>>>>>> Stashed changes

public class RegisterSellerDto {

  private String name;
  private LocalDate birthdate;
  private Email email;
  private PhoneNumber phoneNumber;
  private String bio;

  public RegisterSellerDto(
    String name,
    LocalDate birthdate,
    Email email,
    PhoneNumber phoneNumber,
    String bio
  ) {
    this.name = name;
    this.birthdate = birthdate;
    this.email = email;
    this.phoneNumber = phoneNumber;
    this.bio = bio;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public LocalDate getBirthdate() {
    return birthdate;
  }

  public void setBirthdate(LocalDate birthdate) {
    this.birthdate = birthdate;
  }

  public Email getEmail() {
    return email;
  }

  public void setEmail(Email email) {
    this.email = email;
  }

  public PhoneNumber getPhoneNumber() {
    return phoneNumber;
  }

  public void setPhoneNumber(PhoneNumber phoneNumber) {
    this.phoneNumber = phoneNumber;
  }

  public String getBio() {
    return bio;
  }

  public void setBio(String bio) {
    this.bio = bio;
  }
}
