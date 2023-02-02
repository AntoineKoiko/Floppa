package ulaval.glo2003.common;

import ulaval.glo2003.app.domain.Amount;

import java.time.LocalDate;
import java.time.Period;
import java.util.Optional;

import ulaval.glo2003.app.domain.Date;
import ulaval.glo2003.app.domain.DateTime;
import ulaval.glo2003.app.domain.Email;
import ulaval.glo2003.app.domain.PhoneNumber;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.product.domain.ProductCategory;

public class FieldValidationUtil {

  private static final String PHONE_NUMBER_PATTERN = "\\d{11}";
  private static final String EMAIL_PATTERN =
    "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{1,7}$";
  private static final String DATE_PATTERN =
    "^(19\\d{2}|20[0-9][0-9])-(0[1-9]|1[012])-(0[1-9]|[12][0-9]|3[01])$";
  private static final String DATETIME_PATTERN = "^(\\d{4}(-?\\d\\d){2})[tT]?((\\d\\d:?){1,2}(\\d\\d)?(.\\d{3})?([zZ]|[+-](\\d\\d):?(\\d\\d)))?$" ;
  private static final String AMOUNT_PATTERN = "^[1-9](\\d)*$|^[1-9]\\d*(?:.\\d\\d)$";

  private static final int MINIMAL_AGE = 18;

  private FieldValidationUtil() {}

  public static String validateNotEmptyNotNullString(String value)
    throws InvalidParameterException {
    return Optional
      .ofNullable(value)
      .filter(v -> !v.isBlank())
      .orElseThrow(() -> new InvalidParameterException("Empty value"));
  }

  public static PhoneNumber validatePhoneNumber(String value)
    throws InvalidParameterException {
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

  public static Date validateBirthDate(String value) throws InvalidParameterException {
    Date date = validateDateFormat(value);
    LocalDate birthdate = LocalDate.parse(value);
    LocalDate now = LocalDate.now();
    int age = Period.between(birthdate, now).getYears();
    if (age < MINIMAL_AGE) {
      throw new InvalidParameterException("Seller less than 18 years old.");
    }
    return date;
  }

  public static Date validateDateFormat(String value) throws InvalidParameterException {
    String validateString = validateNotEmptyNotNullString(value);

    if (!validateString.matches(DATE_PATTERN)) {
      throw new InvalidParameterException("Not a date");
    }

    return new Date(validateString);
  }
  
    public static DateTime validateDateTimeFormat(String value) throws InvalidParameterException {
        String validateString = validateNotEmptyNotNullString(value);

        if(!validateString.matches(DATETIME_PATTERN)){
            throw new InvalidParameterException("Not a DateTime");
        }
        return new DateTime(validateString);
    }

    public static Amount validateAmountFormat(String value) throws InvalidParameterException {
        String validateString = validateNotEmptyNotNullString(value);

        if(!validateString.matches(AMOUNT_PATTERN)) {
            throw new InvalidParameterException("Not an amount");
        }
        double Amount = Double.parseDouble(validateString);
        return new Amount(Amount);
    }

<<<<<<< HEAD


=======
    public static ProductCategory validateProductCategory(String value) throws InvalidParameterException {
        String validateString = validateNotEmptyNotNullString(value);

        if (!ProductCategory.isProductCategory(validateString)) {
            throw new InvalidParameterException("Invalid product category");
        }

        return ProductCategory.getProductCategoryFromString(validateString);
    }

    public static Number validateMinimumPrice(Number value) throws InvalidParameterException {
        Number minimum = 1.0;

        if (value.doubleValue() < minimum.doubleValue()) {
            throw new InvalidParameterException("Price must be 1$ or above");
        }

        return value;
    }
>>>>>>> 801f77f (feat(product/api): implement create product endpoint)
}
