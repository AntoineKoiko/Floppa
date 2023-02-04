package ulaval.glo2003.common;

import ulaval.glo2003.app.domain.Date;
import ulaval.glo2003.app.domain.Email;
import ulaval.glo2003.app.domain.PhoneNumber;
import ulaval.glo2003.app.exceptions.InvalidParameterException;

import java.time;
import java.time.Duration;
import java.time.LocalDate;
import java.time.Period;
import java.time.Year;
import java.util.Optional;

public class FieldValidationUtil {
    private static final String PHONE_NUMBER_PATTERN = "\\d{11}";
    private static final String EMAIL_PATTERN =
            "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{1,7}$";
    private static final String DATE_PATTERN = "^19\d{2}|20[0-9][0-9])[-](?:0[1-9]|1[012])[-](?:0[1-9]|[12][0-9]|3[01])$";

    private static final int MINIMAL_AGE = 18;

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
    public static Date validateBirthDate(Date value) throws InvalidParameterException {
        Date date = validateDateFormat(value);
        LocalDate BirthDate = LocalDate.parse(value.getDate());
        LocalDate now = LocalDate.now();
        int age = Period.between(BirthDate,now).getYears();
        if (age < MINIMAL_AGE){
            throw InvalidParameterException("Seller less than 18 years old.");
        }
        return date;
    }

    public static Date validateDateFormat(String value) throws InvalidParameterException {
        String validateString = validateNotEmptyNotNullString(value);

        if (!validateString.matches(DATE_PATTERN)){
            throw new InvalidParameterException("Not a date");
        }
        return new Date(validateString);
    }


