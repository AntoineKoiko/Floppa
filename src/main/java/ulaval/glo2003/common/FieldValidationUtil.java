package ulaval.glo2003.common;

import ulaval.glo2003.app.domain.Email;
import ulaval.glo2003.app.domain.PhoneNumber;
import ulaval.glo2003.app.exceptions.InvalidParameterException;

import java.util.Optional;

public class FieldValidationUtil {
    private static final String PHONE_NUMBER_PATTERN = "\\d{11}";
    private static final String EMAIL_PATTERN =
            "^[a-zA-Z0-9_+&*-]+(?:\\\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\\\.)+[a-zA-Z]{2,7}$";

    private FieldValidationUtil() {
    }

    public static String validateNotEmptyNotNullString(String value)
            throws InvalidParameterException {
        return Optional.ofNullable(value).filter(v -> !v.isBlank()).orElseThrow(
                () -> new InvalidParameterException("Empty value"));
    }

    public static PhoneNumber validatePhoneNumber(String value) throws InvalidParameterException {
        String validateString = validateNotEmptyNotNullString(value);

        if (!validateString.matches(PHONE_NUMBER_PATTERN)) {
            throw new InvalidParameterException("Not a phoneNumber");
        }

        return new PhoneNumber(validateString);
    }

    public static Email validateEmail(String value) throws InvalidParameterException {
        String validateString = validateNotEmptyNotNullString(value);

        if (!validateString.matches(EMAIL_PATTERN)) {
            throw new InvalidParameterException("Not an email");
        }

        return new Email(validateString);
    }
}
