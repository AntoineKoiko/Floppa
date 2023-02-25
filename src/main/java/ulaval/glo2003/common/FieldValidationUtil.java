package ulaval.glo2003.common;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Optional;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.product.domain.ProductCategory;

public class FieldValidationUtil {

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

  public static LocalDate validateDate(String value) throws InvalidParameterException {
    String stringValidatedValue = validateNotEmptyNotNullString(value);

    try {
      return LocalDate.parse(stringValidatedValue, DateTimeFormatter.ISO_LOCAL_DATE);
    } catch (DateTimeParseException e) {
      throw new InvalidParameterException("Invalid date format");
    }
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
