package ulaval.glo2003.seller.api;

import static com.google.common.truth.Truth.assertThat;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.Assert;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.Date;

import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.PhoneNumber;
import ulaval.glo2003.seller.api.SellerAssembler;
import ulaval.glo2003.seller.api.RegisterSellerRequest;
import ulaval.glo2003.seller.domain.RegisterSellerDto;


class SellerAssemblerTest {

    private final String birthdate18years = java.sql.Date.valueOf(LocalDate.now().minusYears(18)).toString();
    private final String tooYoung = java.sql.Date.valueOf(LocalDate.now().minusYears(18).plusDays(1)).toString();
    private final String birthdate = "2001-12-12";
    private final String invalidBirthDate = "12-24-1999";
    private final String name = "John MacDonald";
    private final String bio = "He have a farm. ";
    private final String emptyString = "";

    private final String phoneNumber = "11234567890";
    private final String invalidPhoneNumber = "1234567890";
    private final String validEmail = "john@macdonald.com";
    private final String invalidEmail = "johnatmacdonald.com";
    private SellerAssembler sellerAssembler;
    private RegisterSellerRequest registerSellerRequest;

    @BeforeEach
    void setUp() {
      sellerAssembler = new SellerAssembler();
      registerSellerRequest = new RegisterSellerRequest();
        registerSellerRequest.name = name;
        registerSellerRequest.birthdate = birthdate;
        registerSellerRequest.email = validEmail;
        registerSellerRequest.phoneNumber = phoneNumber;
        registerSellerRequest.bio = bio;
    }

    @Test
    void sellerInformationtoDTOValid () throws InvalidParameterException, MissingParameterException {

        RegisterSellerDto registerSellerDto  = sellerAssembler.toDto(registerSellerRequest);

        assertThat(registerSellerDto.getBio()).isEqualTo(bio);
        assertThat(registerSellerDto.getName()).isEqualTo(name);
        assertThat(registerSellerDto.getEmail().toString()).isEqualTo(validEmail);
        assertThat(registerSellerDto.getPhoneNumber().toString()).isEqualTo(phoneNumber);
        assertThat(registerSellerDto.getBirthdate()).isEqualTo(LocalDate.parse(birthdate));
    }


    @Test
    void sellerbirthdaveInvalidThrows(){
        registerSellerRequest.birthdate = invalidBirthDate;

        Assert.assertThrows(InvalidParameterException.class,
                ()-> sellerAssembler.toDto(registerSellerRequest));
    }

    @Test
    void sellerTooYoungThrows(){
        registerSellerRequest.birthdate = tooYoung;

        Assert.assertThrows(InvalidParameterException.class,
                ()-> sellerAssembler.toDto(registerSellerRequest));
    }

    @Test
    void seller18yoDoesntThrows(){
        registerSellerRequest.birthdate = birthdate18years;
        assertDoesNotThrow(() -> sellerAssembler.toDto(registerSellerRequest) );
    }

    @Test
    void sellerInvalidEmailThrows(){
        registerSellerRequest.email = invalidEmail;

        Assert.assertThrows(InvalidParameterException.class,
                () -> sellerAssembler.toDto(registerSellerRequest));
    }

    @Test
    void sellerInvalidPhoneNumberThrows(){
        registerSellerRequest.phoneNumber = invalidPhoneNumber;

        Assert.assertThrows(InvalidParameterException.class,
                () -> sellerAssembler.toDto(registerSellerRequest));

    }



}