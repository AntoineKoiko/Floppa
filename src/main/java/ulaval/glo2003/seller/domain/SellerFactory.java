package ulaval.glo2003.seller.domain;

import java.time.LocalDateTime;
import java.util.UUID;
import ulaval.glo2003.seller.domain.dto.RegisterSellerDto;

public class SellerFactory {

  public Seller createSeller(RegisterSellerDto registerSellerDto) {
    UUID id = UUID.randomUUID();
    LocalDateTime creationDate = LocalDateTime.now();

    return new Seller(
      id,
      registerSellerDto.getName(),
      registerSellerDto.getBirthdate(),
      registerSellerDto.getEmail(),
      registerSellerDto.getPhoneNumber(),
      registerSellerDto.getBio(),
      creationDate
    );
  }
}
