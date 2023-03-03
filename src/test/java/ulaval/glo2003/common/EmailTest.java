package ulaval.glo2003.common;

import org.junit.jupiter.api.Test;

import static com.google.common.truth.Truth.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class EmailTest {
    private String invalidEmail = "test@test";
    private String validEmail = "test@mail.ca";

    @Test
    void givenInvalidEmail_isValidReturnsFalse() {
        Email email = new Email(invalidEmail);

        assertThat(email.isValid()).isFalse();
    }

    @Test
    void givenValidEmail_isValidReturnsTrue() {
        Email email = new Email(validEmail);

        assertThat(email.isValid()).isTrue();
    }

}