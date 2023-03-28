package ulaval.glo2003.common;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.Optional;
import java.util.regex.Pattern;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.product.domain.ProductCategory;

public class FieldValidationUtil {

  private FieldValidationUtil() {}

  public static String validateNotEmptyNotNullString(String value, String fieldName)
    throws InvalidParameterException, MissingParameterException {
    validateNotNull(value, fieldName);
    return Optional
      .ofNullable(value)
      .filter(v -> !v.isBlank())
      .orElseThrow(() ->
        new InvalidParameterException(
          String.format("field '%s' is empty. Update your request.", fieldName)
        )
      );
  }

  public static void validateNotNull(Object value, String fieldName)
    throws MissingParameterException {
    if (value == null) {
      throw new MissingParameterException("Missing " + fieldName);
    }
  }

  public static LocalDate validateDate(String value, String fieldName)
    throws InvalidParameterException, MissingParameterException {
    String stringValidatedValue = validateNotEmptyNotNullString(value, fieldName);
    try {
      return LocalDate.parse(stringValidatedValue, DateTimeFormatter.ISO_LOCAL_DATE);
    } catch (DateTimeParseException e) {
      try {
        return LocalDate.parse(
          stringValidatedValue,
          DateTimeFormatter.ISO_ZONED_DATE_TIME
        );
      } catch (DateTimeParseException e1) {
        throw new InvalidParameterException(
          String.format(
            "field '%s' is not a valid date. Update your request to ISO format.",
            fieldName
          )
        );
      }
    }
  }

  public static ProductCategory validateProductCategory(String value, String fieldName)
    throws InvalidParameterException, MissingParameterException {
    String validateString = validateNotEmptyNotNullString(value, fieldName).toLowerCase();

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

  public static boolean validateUUID(String value) {
    Pattern UUID_REGEX = Pattern.compile(
      "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$"
    );
    return UUID_REGEX.matcher(value).matches();
  }
}
