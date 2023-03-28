package ulaval.glo2003.product.domain;

import java.util.Arrays;
import java.util.List;

public enum ProductCategory {
  sports,
  electronics,
  apparel,
  beauty,
  housing,
  other;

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
        return ProductCategory.sports;
      case "electronics":
        return ProductCategory.electronics;
      case "apparel":
        return ProductCategory.apparel;
      case "beauty":
        return ProductCategory.beauty;
      case "housing":
        return ProductCategory.housing;
      default:
        return ProductCategory.other;
    }
  }
}
