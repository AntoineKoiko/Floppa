package ulaval.glo2003.product.domain;

import java.util.Date;
import java.util.UUID;

public class ProductFactory {
    private ProductCategory getProductCategoryFromString(String categoryString) {
        switch(categoryString){
            case "sports":
                return ProductCategory.SPORTS;
            case "electronics":
                return ProductCategory.ELECTRONICS;
            case "apparel":
                return ProductCategory.APPAREL;
            case "beauty":
                return ProductCategory.BEAUTY;
            case "housing":
                return ProductCategory.HOUSING;
            default:
                return ProductCategory.OTHER;
        }
    }
    //TODO: replace with DTO
    public Product createProduct(
            String tittle, String description, Number suggestedPrice, String category, UUID sellerId
    ) {
        UUID id = UUID.randomUUID();
        Date creationDate = new Date();
        ProductCategory productCategory = getProductCategoryFromString(category);
        return new Product(id, tittle, description, suggestedPrice, productCategory, sellerId, creationDate);
    }
}
