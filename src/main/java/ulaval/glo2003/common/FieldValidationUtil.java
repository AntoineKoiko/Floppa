package ulaval.glo2003.common;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.Period;
import java.util.Optional;

import ulaval.glo2003.app.domain.Amount;
import ulaval.glo2003.app.domain.Date;
import ulaval.glo2003.app.domain.DateTime;
import ulaval.glo2003.app.domain.Email;
import ulaval.glo2003.app.domain.PhoneNumber;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.product.domain.ProductCategory;

public class FieldValidationUtil {

    private static final String PHONE_NUMBER_PATTERN = "\\d{11}";
    private static final String EMAIL_PATTERN =
            "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{1,7}$";
    private static final String DATE_PATTERN =
            "^(19\\d{2}|20[0-9][0-9])-(0[1-9]|1[012])-(0[1-9]|[12][0-9]|3[01])$";
    private static final String DATETIME_PATTERN =
            "^(\\d{4}(-?\\d\\d){2})[tT]?((\\d\\d:?){1,2}(\\d\\d)?(.\\d{3})?([zZ]|[+-](\\d\\d):?(\\d\\d)))?$";
    private static final String AMOUNT_PATTERN = "^\\d*$|^\\d*(?:.\\d+)$";

    private static final int MINIMAL_AGE = 18;

    private FieldValidationUtil() {
    }

    public static String validateNotEmptyNotNullString(String value)
            throws InvalidParameterException {
        return Optional
                .ofNullable(value)
                .filter(v -> !v.isBlank())
                .orElseThrow(() -> new InvalidParameterException("Empty value"));

    }

    public static String validateTitle(String value) throws MissingParameterException, InvalidParameterException {
        if (validateIsNull(value)) {
            throw new MissingParameterException("Title missing");
        }

        return validateNotEmptyNotNullString(value);
    }

    public static String validateDescription(String value) throws MissingParameterException, InvalidParameterException {
        if (validateIsNull(value)) {
            throw new MissingParameterException("Description missing");
        }

        return validateNotEmptyNotNullString(value);
    }

    public static String validateName(String value) throws MissingParameterException, InvalidParameterException {
        if (validateIsNull(value)) {
            throw new MissingParameterException("Name missing");
        }

        return validateNotEmptyNotNullString(value);
    }

    public static String validateBio(String value) throws MissingParameterException, InvalidParameterException {
        if (validateIsNull(value)) {
            throw new MissingParameterException("Bio missing");
        }

        return validateNotEmptyNotNullString(value);
    }

    public static PhoneNumber validatePhoneNumber(String value)
            throws InvalidParameterException, MissingParameterException {
        if (validateIsNull(value)) {
            throw new MissingParameterException("Phone number missing");
        }

        String validateString = validateNotEmptyNotNullString(value);

        if (!validateString.matches(PHONE_NUMBER_PATTERN)) {
            throw new InvalidParameterException("Not a phoneNumber");
        }

        return new PhoneNumber(validateString);
    }

    public static Email validateEmail(String value) throws InvalidParameterException, MissingParameterException {
        if (validateIsNull(value)) {
            throw new MissingParameterException("Email missing");
        }

        String validateString = validateNotEmptyNotNullString(value);

        if (!validateString.matches(EMAIL_PATTERN)) {
            throw new InvalidParameterException("Not an email");
        }

        return new Email(validateString);
    }

    public static Date validateBirthDate(String value) throws InvalidParameterException, MissingParameterException {
        Date date = validateDateFormat(value);
        LocalDate birthdate = LocalDate.parse(value);
        LocalDate now = LocalDate.now();
        int age = Period.between(birthdate, now).getYears();
        if (age < MINIMAL_AGE) {
            throw new InvalidParameterException("Seller less than 18 years old.");
        }
        return date;
    }

    public static Date validateDateFormat(String value) throws InvalidParameterException, MissingParameterException {
        if (validateIsNull(value)) {
            throw new MissingParameterException("Date missing");
        }

        String validateString = validateNotEmptyNotNullString(value);

        if (!validateString.matches(DATE_PATTERN)) {
            throw new InvalidParameterException("Not a date");
        }

        return new Date(validateString);
    }

    public static ProductCategory validateProductCategory(String value) throws InvalidParameterException, MissingParameterException {
        if (validateIsNull(value)) {
            throw new MissingParameterException("Product category missing");
        }

        String validateString = validateNotEmptyNotNullString(value);

        if (!ProductCategory.isProductCategory(validateString)) {
            throw new InvalidParameterException("Invalid product category");
        }

        return ProductCategory.getProductCategoryFromString(validateString);
    }

    public static Amount validateMinimumPrice(Number value) throws InvalidParameterException, MissingParameterException {
        if (validateIsNull(value)) {
            throw new MissingParameterException("Amount missing");
        }

        Amount amount = new Amount(value.doubleValue());
        Amount minimum = new Amount(1);

        if (amount.getAmount() < minimum.getAmount()) {
            throw new InvalidParameterException("Price must be 1$ or above");
        }

        return amount;
    }

    private static boolean validateIsNull(Object value) {
        return value == null;
    }
}
