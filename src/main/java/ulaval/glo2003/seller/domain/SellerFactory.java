package ulaval.glo2003.seller.domain;

import java.util.UUID;

public class SellerFactory {
    public Seller createSeller(RegisterSellerDto registerSellerDto) {
        return new Seller(UUID.randomUUID(),
                registerSellerDto.getName(),
                registerSellerDto.getBirthdate(),
                registerSellerDto.getEmail(),
                registerSellerDto.getPhoneNumber(),
                registerSellerDto.getBio());
    }
}
