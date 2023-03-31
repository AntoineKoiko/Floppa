package ulaval.glo2003.seller.infra;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.PhoneNumber;
import ulaval.glo2003.seller.domain.Seller;

public class SellerEntityMapper {

  public List<Seller> toSellers(List<SellerEntity> entities) {
    List<Seller> sellers = new ArrayList<>();
    for (SellerEntity entity : entities) {
      sellers.add(toSeller(entity));
    }

    return sellers;
  }

  public SellerEntity toSellerEntity(Seller seller) {
    return new SellerEntity(
      seller.getId().toString(),
      seller.getName(),
      seller.getBirthdate().toString(),
      seller.getEmail().toString(),
      seller.getPhoneNumber().toString(),
      seller.getBio(),
      seller.getCreatedAt().toString()
    );
  }

  public Seller toSeller(SellerEntity sellerEntity) {
    return new Seller(
      UUID.fromString(sellerEntity.getId()),
      sellerEntity.getName(),
      LocalDate.parse(sellerEntity.getBirthdate()),
      new Email(sellerEntity.getEmail()),
      new PhoneNumber(sellerEntity.getPhoneNumber()),
      sellerEntity.getBio(),
      LocalDateTime.parse(sellerEntity.getCreatedAt())
    );
  }
}
