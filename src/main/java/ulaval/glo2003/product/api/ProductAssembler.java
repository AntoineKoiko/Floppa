package ulaval.glo2003.product.api;

import java.util.UUID;
import ulaval.glo2003.app.domain.Amount;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.common.FieldValidationUtil;
import ulaval.glo2003.product.domain.ProductCategory;
import ulaval.glo2003.product.domain.ProductDto;

public class ProductAssembler {
    public ProductDto toDto(ProductRequest productRequest, UUID sellerId)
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
                new Amount(productRequest.suggestedPrice.doubleValue())
        );

    return new ProductDto(title, description, suggestedPrice, productCategory, sellerId);
  }
}
