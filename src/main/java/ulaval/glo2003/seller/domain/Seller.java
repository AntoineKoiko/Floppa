package ulaval.glo2003.seller.domain;


import java.util.UUID;

import ulaval.glo2003.app.domain.DateTime;
import ulaval.glo2003.app.domain.Email;
import ulaval.glo2003.app.domain.PhoneNumber;
import ulaval.glo2003.app.domain.Date;

public class Seller {

    private final UUID id;
    private String name;
    private Date birthdate;
    private Email email;
    private PhoneNumber phoneNumber;
    private String bio;
    private final DateTime createdAt;

    public Seller(
            UUID id,
            String name,
            Date birthdate,
            Email email,
            PhoneNumber phoneNumber,
            String bio,
            DateTime createdAt
    ) {
        this.id = id;
        this.name = name;
        this.birthdate = birthdate;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.bio = bio;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Date getBirthdate() {
        return birthdate;
    }

    public Email getEmail() {
        return email;
    }

    public PhoneNumber getPhoneNumber() {
        return phoneNumber;
    }

    public String getBio() {
        return bio;
    }

    public DateTime getCreatedAt() {
        return createdAt;
    }
}
