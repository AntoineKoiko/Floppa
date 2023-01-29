package ulaval.glo2003.seller.api;

import java.util.Date;

public class RegisterSellerRequest {
    public final String name;
    public final Date birthdate;
    public final String email;
    public final String phoneNumber;
    public final String bio;

    public RegisterSellerRequest(String name, Date birthdate, String email, String phoneNumber, String bio) {
        this.name = name;
        this.birthdate = birthdate;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.bio = bio;
    }
}
