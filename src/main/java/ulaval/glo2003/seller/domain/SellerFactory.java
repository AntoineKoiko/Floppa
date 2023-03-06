package ulaval.glo2003.seller.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class SellerFactory {

  public Seller createSeller(RegisterSellerDto registerSellerDto) {
    UUID id = UUID.randomUUID();
    LocalDateTime creationDate = LocalDateTime.now();

    return new Seller(
      id,
      registerSellerDto.name,
      registerSellerDto.birthdate,
      registerSellerDto.email,
      registerSellerDto.phoneNumber,
      registerSellerDto.bio,
      creationDate
    );
  }

  public Seller createSeller(
    RegisterSellerDto registerSellerDto,
    UUID sellerId,
    LocalDateTime creationDate
  ) {
    return new Seller(
      sellerId,
      registerSellerDto.getName(),
      registerSellerDto.getBirthdate(),
      registerSellerDto.getEmail(),
      registerSellerDto.getPhoneNumber(),
      registerSellerDto.getBio(),
      creationDate
    );
  }
}
