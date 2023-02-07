package ulaval.glo2003.product.domain;

import java.util.Arrays;
import java.util.List;

public enum ProductCategory {
    SPORTS,
    ELECTRONICS,
    APPAREL,
    BEAUTY,
    HOUSING,
    OTHER;

    public static boolean isProductCategory(String categoryString) {
        List<String> categories = Arrays.asList(
                "sports",
                "electronics",
                "apparel",
                "beauty",
                "housing",
                "other"
        );

        return categories.contains(categoryString);
    }

    public static ProductCategory getProductCategoryFromString(String categoryString) {
        switch (categoryString) {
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
}
