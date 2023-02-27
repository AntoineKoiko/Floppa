package ulaval.glo2003.product.api;

import java.util.Optional;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.common.FieldValidationUtil;
import ulaval.glo2003.offer.domain.Offer;
import ulaval.glo2003.product.domain.*;
import ulaval.glo2003.seller.domain.Seller;

public class ProductAssembler {

  public ProductDto toDto(ProductRequest productRequest, UUID sellerId)
<<<<<<< Updated upstream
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
      productRequest.category,
      "category"
    );
    Amount suggestedPrice = new Amount(productRequest.suggestedPrice.doubleValue());

    if (!suggestedPrice.greaterThanOrEq(new Amount(1))) {
      throw new InvalidParameterException("Field suggestedPrice must be 1$ or above");
    }
=======
    throws InvalidParameterException {
    String title = FieldValidationUtil.validateNotEmptyNotNullString(
      productRequest.title
    );
    String description = FieldValidationUtil.validateNotEmptyNotNullString(
      productRequest.description
    );
    ProductCategory productCategory = FieldValidationUtil.validateProductCategory(
      productRequest.category
    );
    Amount suggestedPrice = FieldValidationUtil.validateMinimumPrice(
      productRequest.suggestedPrice
    );
>>>>>>> Stashed changes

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
      Optional.ofNullable(
        FieldValidationUtil.validateProductCategory(category.get(), "category")
      );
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
