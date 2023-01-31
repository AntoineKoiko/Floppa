package ulaval.glo2003.seller.api;

import ulaval.glo2003.seller.domain.RegisterSellerDto;
import ulaval.glo2003.seller.domain.Seller;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class SellerAssembler {
    public RegisterSellerDto toDto(RegisterSellerRequest registerSellerRequest) {
        //TODO: validate data here
        return new RegisterSellerDto(
                registerSellerRequest.name,
               // registerSellerRequest.birthdate,
                 new Date(), //TODO: convert String date send by user to Date
                registerSellerRequest.email,
                registerSellerRequest.phoneNumber,
                registerSellerRequest.bio);
    }

    public SellerResponseDto toResponse(Seller seller) {
        return new SellerResponseDto(
                seller.getId(),
                seller.getName(),
                seller.getBirthdate(),
                seller.getEmail(),
                seller.getPhoneNumber(),
                seller.getBio(),
                seller.getCreatedAt()
        );
    }

    public List<SellerResponseDto> toResponse(List<Seller> sellers) {
        return sellers.stream().map(this::toResponse).collect(Collectors.toList());
    }
}
