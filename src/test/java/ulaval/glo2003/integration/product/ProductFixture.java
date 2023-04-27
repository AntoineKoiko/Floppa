package ulaval.glo2003.integration.product;

import ulaval.glo2003.integration.product.request.CreateProductRequest;
import ulaval.glo2003.product.api.CreateOfferRequest;

public class ProductFixture {

  public static CreateProductRequest createProductValidRequest() {
    return new CreateProductRequest("My title", "My description", 10.0, "beauty");
  }

  public static CreateOfferRequest createProductOfferValidRequest() {
    String msg = "";

    while (msg.length() < 101) {
      msg += "a";
    }
    CreateOfferRequest request = new CreateOfferRequest();
    request.amount = 10000.0;
    request.message = msg;
    return request;
  }
}
