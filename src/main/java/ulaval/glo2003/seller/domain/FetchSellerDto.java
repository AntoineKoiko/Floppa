package ulaval.glo2003.seller.domain;

import ulaval.glo2003.app.domain.Date;

import java.util.List;
import java.util.UUID;

import ulaval.glo2003.app.domain.DateTime;
import ulaval.glo2003.app.domain.Email;
import ulaval.glo2003.product.domain.ProductDto;

public class FetchSellerDto {

    private final UUID id;
    private String name;
    private Date birthdate;
    //TODO: use generic type Email
    private String email;
    //TODO: use generic type PhoneNumber
    private String phoneNumber;
    private String bio;
    private final DateTime createdAt;
    private List<ProductDto> products;

    public FetchSellerDto(
            UUID id,
            String name,
            Date birthdate,
            String email,
            String phoneNumber,
            String bio,
            DateTime createdAt,
            List<ProductDto> products
    ) {
        this.id = id;
        this.name = name;
        this.birthdate = birthdate;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.bio = bio;
        this.createdAt = createdAt;
        this.products = products;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(Date birthdate) {
        this.birthdate = birthdate;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public DateTime getCreatedAt() {
        return createdAt;
    }

    public List<ProductDto> getProducts() {
        return products;
    }

    public void setProducts(List<ProductDto> products) {
        this.products = products;
    }
}
