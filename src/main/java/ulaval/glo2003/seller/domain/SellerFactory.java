package ulaval.glo2003.seller.domain;

import java.util.Date;
import java.util.UUID;
import ulaval.glo2003.app.domain.Email;
import ulaval.glo2003.app.domain.PhoneNumber;

public class SellerFactory {

  public Seller createSeller(
    String name,
    Date birthdate,
    Email email,
    PhoneNumber phoneNumber,
    String bio
  ) {
    UUID id = UUID.randomUUID();
    Date creationDate = new Date();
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
