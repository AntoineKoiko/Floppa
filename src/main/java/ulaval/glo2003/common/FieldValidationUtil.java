package ulaval.glo2003.common;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.Optional;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.product.domain.Product;
import ulaval.glo2003.product.domain.ProductCategory;

public class FieldValidationUtil {

<<<<<<< Updated upstream
  private FieldValidationUtil() {}

  public static String validateNotEmptyNotNullString(String value, String fieldName)
    throws MissingParameterException {
    return Optional
      .ofNullable(value)
      .filter(v -> !v.isBlank())
      .orElseThrow(() ->
        new MissingParameterException(
          String.format("field '%s' is empty or null. Update your request.", fieldName)
        )
      );
=======
  private static final String PHONE_NUMBER_PATTERN = "\\d{11}";
  private static final String EMAIL_PATTERN =
    "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{1,7}$";
  private static final String DATE_PATTERN =
    "^(19\\d{2}|20[0-9][0-9])-(0[1-9]|1[012])-(0[1-9]|[12][0-9]|3[01])$";
  private static final String DATETIME_PATTERN =
    "^(\\d{4}(-?\\d\\d){2})[tT]?((\\d\\d:?){1,2}(\\d\\d)?(.\\d{3})?([zZ]|[+-](\\d\\d):?(\\d\\d)))?$";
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
>>>>>>> Stashed changes
  }

  public static void validateNotNull(Object value, String fieldName)
    throws InvalidParameterException {
    if (value == null) {
      throw new InvalidParameterException("Missing " + fieldName);
    }
  }

  public static LocalDate validateDate(String value, String fieldName)
    throws InvalidParameterException, MissingParameterException {
    String stringValidatedValue = validateNotEmptyNotNullString(value, fieldName);

    try {
      return LocalDate.parse(stringValidatedValue, DateTimeFormatter.ISO_LOCAL_DATE);
    } catch (DateTimeParseException e) {
      throw new InvalidParameterException(
        String.format(
          "field '%s' is not a valid date. Update your request to ISO format.",
          fieldName
        )
      );
    }
  }

<<<<<<< Updated upstream
  public static ProductCategory validateProductCategory(String value, String fieldName)
    throws InvalidParameterException, MissingParameterException {
    String validateString = validateNotEmptyNotNullString(value, fieldName).toLowerCase();
=======
  public static DateTime validateDateTimeFormat(String value)
    throws InvalidParameterException {
    String validateString = validateNotEmptyNotNullString(value);

    if (!validateString.matches(DATETIME_PATTERN)) {
      throw new InvalidParameterException("Not a DateTime");
    }
    return new DateTime(validateString);
  }

  public static Amount validateAmountFormat(String value)
    throws InvalidParameterException {
    String validateString = validateNotEmptyNotNullString(value);

    if (!validateString.matches(AMOUNT_PATTERN)) {
      throw new InvalidParameterException("Not an amount");
    }
    double Amount = Double.parseDouble(validateString);
    return new Amount(Amount);
  }

  public static ProductCategory validateProductCategory(String value)
    throws InvalidParameterException {
    String validateString = validateNotEmptyNotNullString(value);
>>>>>>> Stashed changes

    if (!ProductCategory.isProductCategory(validateString)) {
      throw new InvalidParameterException(
        String.format(
          "field '%s' is not a valid category of product. Update your request. Valid categories are: %s",
          fieldName,
          Arrays.toString(ProductCategory.values())
        )
      );
    }

    return ProductCategory.getProductCategoryFromString(validateString);
  }
<<<<<<< Updated upstream
=======

  public static Amount validateMinimumPrice(Amount value)
    throws InvalidParameterException {
    Amount minimum = new Amount(1);

    if (value.getAmount() < minimum.getAmount()) {
      throw new InvalidParameterException("Price must be 1$ or above");
    }

    return value;
  }
>>>>>>> Stashed changes
}
