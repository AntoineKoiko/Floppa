package ulaval.glo2003.product.api;

import java.util.UUID;

import ulaval.glo2003.app.domain.Amount;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.common.FieldValidationUtil;
import ulaval.glo2003.product.domain.ProductCategory;
import ulaval.glo2003.product.domain.ProductDto;

public class ProductAssembler {
    public ProductDto toDto(ProductRequest productRequest, UUID sellerId)
            throws InvalidParameterException, MissingParameterException {
        String title = FieldValidationUtil.validateTitle(
                productRequest.title
        );
        String description = FieldValidationUtil.validateDescription(
                productRequest.description
        );
        ProductCategory productCategory = FieldValidationUtil.validateProductCategory(
                productRequest.category
        );
        Amount suggestedPrice = FieldValidationUtil.validateMinimumPrice(
                productRequest.suggestedPrice
        );

        return new ProductDto(title, description, suggestedPrice, productCategory, sellerId);
    }
}
