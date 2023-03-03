package ulaval.glo2003.common;

import static com.google.common.truth.Truth.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PhoneNumberTest {

  String validPhoneNumber = "01112223333";
  String invalidPhoneNumber = "11100011";

  @Test
  void givenInvalidStringPhoneNumber_isValidReturnsFalse() {
    PhoneNumber phoneNumber = new PhoneNumber(invalidPhoneNumber);

    assertThat(phoneNumber.isValid()).isFalse();
  }

  @Test
  void givenValidStringPhoneNumber_isValidReturnsTrue() {
    PhoneNumber phoneNumber = new PhoneNumber(validPhoneNumber);

    assertThat(phoneNumber.isValid()).isTrue();
  }
}
