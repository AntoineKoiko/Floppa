package ulaval.glo2003.seller.domain;


import java.util.UUID;

import ulaval.glo2003.app.domain.Date;
import ulaval.glo2003.app.domain.DateTime;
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
