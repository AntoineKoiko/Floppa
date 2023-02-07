package ulaval.glo2003.product.api;

import ulaval.glo2003.product.domain.Product;

public class ProductResponse {

    // TODO: location or Location?
    public final String location;

    public ProductResponse(Product product) {
        // TODO : Replace with URI from Main?
        String baseURL = "http://localhost:8080/";
        String section = "products/";
        String productId = product.getId().toString();

        this.location = baseURL + section + productId;
    }
}
