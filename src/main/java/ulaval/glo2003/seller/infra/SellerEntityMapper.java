package ulaval.glo2003.seller.infra;

import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.PhoneNumber;
import ulaval.glo2003.seller.domain.Seller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class SellerEntityMapper {
    public SellerEntity toSellerEntity(Seller seller) {
        return new SellerEntity(
            seller.getId().toString(),
            seller.getName(),
            seller.getBirthdate().format(DateTimeFormatter.ISO_DATE),
            seller.getEmail().toString(),
            seller.getPhoneNumber().toString(),
            seller.getBio(),
            seller.getCreatedAt().format(DateTimeFormatter.ISO_DATE)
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
