package ulaval.glo2003.seller.domain;

import ulaval.glo2003.product.domain.ProductDto;

import java.util.Date;
import java.util.List;
import java.util.UUID;

public class SellerDto {
    private final UUID id;
    private String name;
    private Date birthdate;
    //TODO: use generic type Email
    private String email;
    //TODO: use generic type PhoneNumber
    private String phoneNumber;
    private String bio;
    private final Date createdAt;
    private List<ProductDto> products;
    public SellerDto(UUID id, String name, Date birthdate, String email, String phoneNumber, String bio, Date createdAt, List<ProductDto> products) {
        this.id = id;
        this.name = name;
        this.birthdate = birthdate;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.bio = bio;
        this.createdAt = createdAt;
        this.products = products;
    }
}
