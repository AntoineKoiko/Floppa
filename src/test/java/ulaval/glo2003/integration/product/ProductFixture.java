package ulaval.glo2003.integration.product;

import ulaval.glo2003.integration.product.request.CreateProductRequest;

public class ProductFixture {

  public static CreateProductRequest createValidRequest() {
    return new CreateProductRequest("My title", "My description", 10.0, "beauty");
  }
}
