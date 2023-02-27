package ulaval.glo2003.seller.api;

<<<<<<< Updated upstream
import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.stream.Collectors;
=======
import java.util.List;
import java.util.stream.Collectors;
import ulaval.glo2003.app.domain.Date;
import ulaval.glo2003.app.domain.Email;
import ulaval.glo2003.app.domain.PhoneNumber;
>>>>>>> Stashed changes
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.FieldValidationUtil;
import ulaval.glo2003.common.PhoneNumber;
import ulaval.glo2003.seller.domain.RegisterSellerDto;
import ulaval.glo2003.seller.domain.Seller;

public class SellerAssembler {

<<<<<<< Updated upstream
  private static final int MINIMAL_AGE = 18;
=======
  public RegisterSellerDto toDto(RegisterSellerRequest registerSellerRequest)
    throws InvalidParameterException {
    //TODO: validate data here
    Email email = FieldValidationUtil.validateEmail(registerSellerRequest.email);
    PhoneNumber phoneNumber = FieldValidationUtil.validatePhoneNumber(
      registerSellerRequest.phoneNumber
    );
    Date birthDate = FieldValidationUtil.validateBirthDate(
      registerSellerRequest.birthdate
    );
>>>>>>> Stashed changes

  public RegisterSellerDto toDto(RegisterSellerRequest registerSellerRequest)
    throws InvalidParameterException, MissingParameterException {
    String name = FieldValidationUtil.validateNotEmptyNotNullString(
      registerSellerRequest.name,
      "name"
    );
    String bio = FieldValidationUtil.validateNotEmptyNotNullString(
      registerSellerRequest.bio,
      "bio"
    );
    Email email = new Email(
      FieldValidationUtil.validateNotEmptyNotNullString(
        registerSellerRequest.email,
        "email"
      )
    );
    PhoneNumber phoneNumber = new PhoneNumber(
      FieldValidationUtil.validateNotEmptyNotNullString(
        registerSellerRequest.phoneNumber,
        "phoneNumber"
      )
    );
    LocalDate birthDate = FieldValidationUtil.validateDate(
      registerSellerRequest.birthdate,
      "birthdate"
    );

    if (!email.isValid()) {
      throw new InvalidParameterException("Invalid email");
    }
    if (!phoneNumber.isValid()) {
      throw new InvalidParameterException("Invalid phoneNumber");
    }

    LocalDate now = LocalDate.now();
    int age = Period.between(birthDate, now).getYears();
    if (age < MINIMAL_AGE) {
      throw new InvalidParameterException("Seller less than 18 years old.");
    }

    return new RegisterSellerDto(name, birthDate, email, phoneNumber, bio);
  }

  public SellerResponseDto toResponse(Seller seller) {
    return new SellerResponseDto(
      seller.getId(),
      seller.getName(),
      seller.getBirthdate(),
      seller.getEmail().toString(),
      seller.getPhoneNumber().toString(),
      seller.getBio(),
      seller.getCreatedAt()
    );
  }

  public List<SellerResponseDto> toResponse(List<Seller> sellers) {
    return sellers.stream().map(this::toResponse).collect(Collectors.toList());
  }
}
