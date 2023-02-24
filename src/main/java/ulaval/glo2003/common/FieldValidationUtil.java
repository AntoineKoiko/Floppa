package ulaval.glo2003.common;

import java.time.LocalDate;
import java.time.Period;
import java.util.Optional;
import ulaval.glo2003.app.domain.Date;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.product.domain.ProductCategory;

public class FieldValidationUtil {

  private static final String DATE_PATTERN =
    "^(19\\d{2}|20[0-9][0-9])-(0[1-9]|1[012])-(0[1-9]|[12][0-9]|3[01])$";

  private static final int MINIMAL_AGE = 18;

  private FieldValidationUtil() {}

  public static String validateNotEmptyNotNullString(String value)
    throws InvalidParameterException {
    return Optional
      .ofNullable(value)
      .filter(v -> !v.isBlank())
      .orElseThrow(() -> new InvalidParameterException("Empty value"));
  }

  public static void validateNotNull(Object value, String fieldName)
    throws InvalidParameterException {
    if (value == null) {
      throw new InvalidParameterException("Missing " + fieldName);
    }
  }

  public static String validateTitle(String value)
    throws MissingParameterException, InvalidParameterException {
    if (validateIsNull(value)) {
      throw new MissingParameterException("Title missing");
    }

    return validateNotEmptyNotNullString(value);
  }

  public static String validateDescription(String value)
    throws MissingParameterException, InvalidParameterException {
    if (validateIsNull(value)) {
      throw new MissingParameterException("Description missing");
    }

    return validateNotEmptyNotNullString(value);
  }

  public static String validateName(String value)
    throws MissingParameterException, InvalidParameterException {
    if (validateIsNull(value)) {
      throw new MissingParameterException("Name missing");
    }

    return validateNotEmptyNotNullString(value);
  }

  public static String validateBio(String value)
    throws MissingParameterException, InvalidParameterException {
    if (validateIsNull(value)) {
      throw new MissingParameterException("Bio missing");
    }

    return validateNotEmptyNotNullString(value);
  }

  public static Date validateBirthDate(String value)
    throws InvalidParameterException, MissingParameterException {
    Date date = validateDateFormat(value);
    LocalDate birthdate = LocalDate.parse(value);
    LocalDate now = LocalDate.now();
    int age = Period.between(birthdate, now).getYears();
    if (age < MINIMAL_AGE) {
      throw new InvalidParameterException("Seller less than 18 years old.");
    }
    return date;
  }

  public static Date validateDateFormat(String value)
    throws InvalidParameterException, MissingParameterException {
    if (validateIsNull(value)) {
      throw new MissingParameterException("Date missing");
    }

    String validateString = validateNotEmptyNotNullString(value);

    if (!validateString.matches(DATE_PATTERN)) {
      throw new InvalidParameterException("Not a date");
    }

    return new Date(validateString);
  }

  public static ProductCategory validateProductCategory(String value)
    throws InvalidParameterException, MissingParameterException {
    if (validateIsNull(value)) {
      throw new MissingParameterException("Product category missing");
    }

    String validateString = validateNotEmptyNotNullString(value);

    if (!ProductCategory.isProductCategory(validateString)) {
      throw new InvalidParameterException("Invalid product category");
    }

    return ProductCategory.getProductCategoryFromString(validateString);
  }

  private static boolean validateIsNull(Object value) {
    return value == null;
  }
}
