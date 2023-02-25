package ulaval.glo2003.seller.domain;

import java.time.LocalDate;
import java.util.UUID;
import ulaval.glo2003.app.domain.DateTime;
import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.PhoneNumber;

public class SellerFactory {

  public Seller createSeller(
    String name,
    LocalDate birthdate,
    Email email,
    PhoneNumber phoneNumber,
    String bio
  ) {
    UUID id = UUID.randomUUID();
    java.util.Date now = new java.util.Date();
    DateTime creationDate = new DateTime(now.toString());
    return new Seller(id, name, birthdate, email, phoneNumber, bio, creationDate);
  }

  public Seller createSeller(RegisterSellerDto registerSellerDto) {
    return createSeller(
      registerSellerDto.getName(),
      registerSellerDto.getBirthdate(),
      registerSellerDto.getEmail(),
      registerSellerDto.getPhoneNumber(),
      registerSellerDto.getBio()
    );
  }
}
