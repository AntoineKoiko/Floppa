package ulaval.glo2003.seller.api;

import ulaval.glo2003.seller.domain.Email;
import ulaval.glo2003.seller.domain.PhoneNumber;
import ulaval.glo2003.seller.domain.RegisterSellerDto;
import ulaval.glo2003.seller.domain.Seller;

import java.util.List;

public class SellerAssembler {
    public RegisterSellerDto toDto(RegisterSellerRequest registerSellerRequest) {
        Email email = new Email(registerSellerRequest.email);
        PhoneNumber phoneNumber = new PhoneNumber(registerSellerRequest.phoneNumber);
        RegisterSellerDto registerSellerDto = new RegisterSellerDto(
                registerSellerRequest.name,
                registerSellerRequest.birthdate,
                email,
                phoneNumber,
                registerSellerRequest.bio);
        return registerSellerDto;
    }

    public SellerListResponseDto toSellerListResponseDto(List<Seller> sellers) {
        return new SellerListResponseDto(sellers);
    }
}
