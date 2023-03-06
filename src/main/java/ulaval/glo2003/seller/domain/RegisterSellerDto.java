package ulaval.glo2003.seller.domain;

import java.time.LocalDate;
import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.PhoneNumber;

public class RegisterSellerDto {

  public final String name;
  public final LocalDate birthdate;
  public final Email email;
  public final PhoneNumber phoneNumber;
  public final String bio;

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
}
