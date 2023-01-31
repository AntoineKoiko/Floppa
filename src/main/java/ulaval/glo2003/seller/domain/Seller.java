package ulaval.glo2003.seller.domain;

import java.util.Date;
import java.util.UUID;

public class Seller {
    private final UUID id;
    private String name;
    private Date birthdate;
    //TODO: use generic type Email
    private String email;
    //TODO: use generic type PhoneNumber
    private String phoneNumber;
    private String bio;
    private final Date createdAt;

    public Seller(UUID id, String name, Date birthdate, String email, String phoneNumber, String bio, Date createdAt) {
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

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getBio() {
        return bio;
    }

    public Date getCreatedAt() {
        return createdAt;
    }
}
