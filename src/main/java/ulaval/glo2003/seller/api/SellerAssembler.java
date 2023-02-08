package ulaval.glo2003.seller.api;


import java.util.List;
import java.util.stream.Collectors;

import ulaval.glo2003.app.domain.Date;
import ulaval.glo2003.app.domain.Email;
import ulaval.glo2003.app.domain.PhoneNumber;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.common.FieldValidationUtil;
import ulaval.glo2003.seller.domain.RegisterSellerDto;
import ulaval.glo2003.seller.domain.Seller;

public class SellerAssembler {

    public RegisterSellerDto toDto(RegisterSellerRequest registerSellerRequest)
            throws InvalidParameterException, MissingParameterException {
        String name = FieldValidationUtil.validateName(registerSellerRequest.name);
        String bio = FieldValidationUtil.validateBio(registerSellerRequest.bio);
        Email email = FieldValidationUtil.validateEmail(registerSellerRequest.email);
        PhoneNumber phoneNumber = FieldValidationUtil.validatePhoneNumber(
                registerSellerRequest.phoneNumber
        );
        Date birthDate = FieldValidationUtil.validateBirthDate(registerSellerRequest.birthdate);

        return new RegisterSellerDto(
                name,
                birthDate,
                email,
                phoneNumber,
                bio
        );
    }

    public SellerResponseDto toResponse(Seller seller) {
        return new SellerResponseDto(
                seller.getId(),
                seller.getName(),
                seller.getBirthdate(),
                seller.getEmail().getEmail(),
                seller.getPhoneNumber().getNumber(),
                seller.getBio(),
                seller.getCreatedAt()
        );
    }

    public List<SellerResponseDto> toResponse(List<Seller> sellers) {
        return sellers.stream().map(this::toResponse).collect(Collectors.toList());
    }
}
