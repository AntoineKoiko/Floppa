package ulaval.glo2003.seller.domain;

import java.util.Date;
import java.util.UUID;

public class SellerFactory {

    //TODO: replace parameter by a DTO
    public Seller createSeller(String name, Date birthdate, String email, String phoneNumber, String bio) {
        UUID id = UUID.randomUUID();
        Date creationDate = new Date();
        return new Seller(id, name, birthdate, email, phoneNumber, bio, creationDate);
    }
}
