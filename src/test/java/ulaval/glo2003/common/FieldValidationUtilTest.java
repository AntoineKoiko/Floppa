package ulaval.glo2003.common;

import static com.google.common.truth.Truth.assertThat;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import org.junit.Assert;
import org.junit.jupiter.api.Test;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.product.domain.ProductCategory;

class FieldValidationUtilTest {

  private String field = "field";

  @Test
  void validateNotEmptyNotNullStringReturnOriginalStringIfNotBlank()
    throws MissingParameterException, InvalidParameterException {
    String aString = "String";

    String aTester = FieldValidationUtil.validateNotEmptyNotNullString(aString, field);

    assertThat(aTester).isEqualTo(aString);
  }

  @Test
  void validateNotEmptyNotNullStringThrowsInvalidOnEmptyString() {
    String emptyString = "";

    Assert.assertThrows(
      InvalidParameterException.class,
      () -> FieldValidationUtil.validateNotEmptyNotNullString(emptyString, field)
    );
  }

  @Test
  void validateNotNullThowsOnNull() {
    Assert.assertThrows(
      MissingParameterException.class,
      () -> FieldValidationUtil.validateNotNull(null, field)
    );
  }

  @Test
  void validateDateFormatYYYYMMDD()
    throws InvalidParameterException, MissingParameterException {
    String dateString = "2001-12-12";
    LocalDate validDate = LocalDate.parse(dateString);

    LocalDate datetoTest = FieldValidationUtil.validateDate(dateString, field);

    assertThat(datetoTest).isEqualTo(validDate);
  }

  @Test
  void validateDateFormatYYYYMMDDTHHHHHH()
    throws InvalidParameterException, MissingParameterException {
    String dateString = "2020-05-01T22:49:56.917Z";
    LocalDate validDate = LocalDate.parse(
      dateString,
      DateTimeFormatter.ISO_ZONED_DATE_TIME
    );

    LocalDate datetoTest = FieldValidationUtil.validateDate(dateString, field);

    assertThat(datetoTest).isEqualTo(validDate);
  }

  @Test
  void validateDateFormatThrowsOnInvalidDateFormat() {
    String invalidDate = "12-24-1999";

    Assert.assertThrows(
      InvalidParameterException.class,
      () -> FieldValidationUtil.validateDate(invalidDate, field)
    );
  }

  @Test
  void validateProductCategoryReturnValidProductCategory()
    throws InvalidParameterException, MissingParameterException {
    String category = "sports";

    ProductCategory productCategory = FieldValidationUtil.validateProductCategory(
      category,
      field
    );

    assertThat(productCategory).isEqualTo(ProductCategory.SPORTS);
  }

  @Test
  void validateProductCategoryThrowsOnInvalidProductCategory() {
    String invalidCategory = "clothing";

    Assert.assertThrows(
      InvalidParameterException.class,
      () -> FieldValidationUtil.validateProductCategory(invalidCategory, field)
    );
  }

  @Test
  void validateUUIDReturnTrueOnValidUUID() {
    UUID UUIDvalid = UUID.randomUUID();
    assertThat(FieldValidationUtil.validateUUID(UUIDvalid.toString())).isTrue();
  }

  @Test
  void validateUUIDReturnFalseOnInvalidUUID() {
    String invalidUUID = "12345";
    String otherInvalidUUID = "abc";
    String anotherInvalidUUID = "1-1-1-1";

    assertThat(FieldValidationUtil.validateUUID(invalidUUID)).isFalse();
    assertThat(FieldValidationUtil.validateUUID(otherInvalidUUID)).isFalse();
    assertThat(FieldValidationUtil.validateUUID(anotherInvalidUUID)).isFalse();
  }
}
