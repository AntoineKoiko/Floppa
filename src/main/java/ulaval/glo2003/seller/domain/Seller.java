package ulaval.glo2003.seller.domain;

import java.util.Date;
import java.util.UUID;

public class Seller {
    private final UUID id;
    private String name;
    private Date birthdate;
    private Email email;
    private PhoneNumber phoneNumber;
    private String bio;

    public Seller(UUID id, String name, Date birthdate, Email email, PhoneNumber phoneNumber, String bio) {
        this.id = id;
        this.name = name;
        this.birthdate = birthdate;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.bio = bio;
    }

    public UUID getId() {
        return id;
    }
}
