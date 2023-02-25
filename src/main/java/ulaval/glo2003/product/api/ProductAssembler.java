package ulaval.glo2003.product.api;

import java.util.Optional;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.common.FieldValidationUtil;
import ulaval.glo2003.product.domain.ProductCategory;
import ulaval.glo2003.product.domain.ProductDto;
import ulaval.glo2003.product.domain.SearchProductFilterDto;

public class ProductAssembler {

  public ProductDto toDto(ProductRequest productRequest, UUID sellerId)
    throws InvalidParameterException, MissingParameterException {
    String title = FieldValidationUtil.validateNotEmptyNotNullString(
      productRequest.title,
      "title"
    );
    String description = FieldValidationUtil.validateNotEmptyNotNullString(
      productRequest.description,
      "description"
    );
    ProductCategory productCategory = FieldValidationUtil.validateProductCategory(
      productRequest.category
    );
    Amount suggestedPrice = new Amount(productRequest.suggestedPrice.doubleValue());

    if (!suggestedPrice.greaterThanOrEq(new Amount(1))) {
      throw new InvalidParameterException("Price must be 1$ or above");
    }

    return new ProductDto(title, description, suggestedPrice, productCategory, sellerId);
  }

  public SearchProductFilterDto toDto(
    Optional<UUID> sellerId,
    Optional<String> title,
    Optional<String> category,
    Optional<String> minimumPrice,
    Optional<String> maximumPrice
  ) throws InvalidParameterException, MissingParameterException {
    Optional<ProductCategory> productCategory = Optional.empty();
    Optional<Amount> minPrice = Optional.empty();
    Optional<Amount> maxPrice = Optional.empty();

    if (category.isPresent()) productCategory =
      Optional.ofNullable(FieldValidationUtil.validateProductCategory(category.get()));
    if (minimumPrice.isPresent()) minPrice =
      Optional.of(new Amount(Double.valueOf(minimumPrice.get())));
    if (maximumPrice.isPresent()) maxPrice =
      Optional.of(new Amount(Double.valueOf(maximumPrice.get())));

    return new SearchProductFilterDto(
      sellerId,
      title,
      productCategory,
      minPrice,
      maxPrice
    );
  }
}
