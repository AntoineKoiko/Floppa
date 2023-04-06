package ulaval.glo2003.integration.seller;

import ulaval.glo2003.integration.seller.request.CreateSellerRequest;

public class SellerFixture {

  public static CreateSellerRequest createValidRequest() {
    return new CreateSellerRequest(
      "John",
      "2001-01-31",
      "john@gmail.com",
      "06337308861",
      "my bio"
    );
  }
}
