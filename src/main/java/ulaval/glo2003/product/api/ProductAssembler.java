package ulaval.glo2003.product.api;

import java.util.Optional;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.common.FieldValidationUtil;
import ulaval.glo2003.product.domain.*;

public class ProductAssembler {

  public ProductDto sellProductRequestToDto(ProductRequest productRequest, UUID sellerId)
    throws InvalidParameterException, MissingParameterException {
    if (sellerId == null) {
      throw new MissingParameterException("Parameter X-Seller-Id is null");
    }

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

    FieldValidationUtil.validateNotNull(productRequest.suggestedPrice, "suggestedPrice");

    Amount suggestedPrice = new Amount(productRequest.suggestedPrice.doubleValue());

    if (!suggestedPrice.greaterThanOrEq(new Amount(1))) {
      throw new InvalidParameterException("Field suggestedPrice must be 1$ or above");
    }

    return new ProductDto(title, description, suggestedPrice, productCategory, sellerId);
  }

  public SearchProductFilterDto sellProductRequestToDto(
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
    if (minimumPrice.isPresent()) {
      try {
        minPrice = Optional.of(new Amount(Double.parseDouble(minimumPrice.get())));
      } catch (NumberFormatException e) {
        throw new InvalidParameterException("Field minimumPrice must be a number");
      }
    }

    if (maximumPrice.isPresent()) {
      try {
        maxPrice = Optional.of(new Amount(Double.parseDouble(maximumPrice.get())));
      } catch (NumberFormatException e) {
        throw new InvalidParameterException("Field maximumPrice must be a number");
      }
    }

    return new SearchProductFilterDto(
      sellerId,
      title,
      productCategory,
      minPrice,
      maxPrice
    );
  }

  public SellProductDto sellProductRequestToDto(
    SellProductRequest sellProductRequest,
    UUID productId,
    UUID sellerId
  ) throws MissingParameterException {
    FieldValidationUtil.validateNotNull(sellProductRequest.username, "username");
    FieldValidationUtil.validateNotNull(productId, "productId");
    FieldValidationUtil.validateNotNull(sellerId, "sellerId");

    return new SellProductDto(sellProductRequest.username, productId, sellerId);
  }
}
