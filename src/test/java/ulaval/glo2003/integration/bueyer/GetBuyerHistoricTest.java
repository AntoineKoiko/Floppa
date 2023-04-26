package ulaval.glo2003.integration.bueyer;

import static com.google.common.truth.Truth.assertThat;

import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.net.URI;
import org.junit.jupiter.api.Test;
import ulaval.glo2003.integration.ErrorResponse;
import ulaval.glo2003.integration.IApiTest;
import ulaval.glo2003.integration.bueyer.response.OffersHistoricResponse;
import ulaval.glo2003.integration.product.ProductFixture;
import ulaval.glo2003.integration.product.request.CreateProductRequest;
import ulaval.glo2003.integration.seller.SellerFixture;
import ulaval.glo2003.integration.seller.request.CreateSellerRequest;
import ulaval.glo2003.product.api.CreateOfferRequest;
import ulaval.glo2003.product.api.SellProductRequest;

public class GetBuyerHistoricTest extends IApiTest {

  private Response getHistoric(String buyerUsername) {
    return target("/buyers/" + buyerUsername).request().get();
  }

  private String getValidSellerId() {
    CreateSellerRequest request = SellerFixture.createValidRequest();

    Response response = target("/sellers")
      .request()
      .post(Entity.entity(request, MediaType.APPLICATION_JSON_TYPE));
    String location = response.getHeaderString("Location");
    URI uri = URI.create(location);
    String[] segments = uri.getPath().split("/");
    String uuid = segments[segments.length - 1];
    return uuid;
  }

  private String getValidProductId(CreateProductRequest request, String sellerId) {
    Response response = target("/products")
      .request()
      .header("X-Seller-Id", sellerId)
      .post(Entity.entity(request, MediaType.APPLICATION_JSON_TYPE));
    String location = response.getHeaderString("Location");
    URI uri = URI.create(location);
    String[] segments = uri.getPath().split("/");
    String uuid = segments[segments.length - 1];
    return uuid;
  }

  private void createOffer(
    String productId,
    String buyerUsername,
    CreateOfferRequest request
  ) {
    Response response = target("/products/" + productId + "/offers")
      .request()
      .header("X-Buyer-Username", buyerUsername)
      .post(Entity.entity(request, MediaType.APPLICATION_JSON_TYPE));

    if (response.getStatus() != 201) {
      throw new RuntimeException("Failed to create offer");
    }
  }

  private void sellProduct(String buyerUsername, String productId, String sellerId) {
    SellProductRequest request = new SellProductRequest();
    request.username = buyerUsername;

    Response response = target("/products/" + productId + "/sell")
      .request()
      .header("X-Seller-Id", sellerId)
      .post(Entity.entity(request, MediaType.APPLICATION_JSON_TYPE));

    if (response.getStatus() != 200) {
      throw new RuntimeException("Failed to sell product");
    }
  }

  @Test
  void givenUnknownBuyerReturnNotFound() {
    String buyerUsername = "unknownBuyer";

    Response response = getHistoric(buyerUsername);

    assertThat(response.getStatus()).isEqualTo(404);

    ErrorResponse responseBody = response.readEntity(ErrorResponse.class);
    assertThat(responseBody.code).isEqualTo("ITEM_NOT_FOUND");
  }

  @Test
  void givenBuyerWithOneOfferReturnHistoric() {
    String buyerUsername = "buyerWithOffer";
    String sellerId = getValidSellerId();
    String productId = getValidProductId(
      ProductFixture.createProductValidRequest(),
      sellerId
    );
    createOffer(
      productId,
      buyerUsername,
      ProductFixture.createProductOfferValidRequest()
    );

    Response response = getHistoric(buyerUsername);

    assertThat(response.getStatus()).isEqualTo(200);

    OffersHistoricResponse responseBody = response.readEntity(
      OffersHistoricResponse.class
    );
    assertThat(responseBody.offerHistory.length).isEqualTo(1);
  }

  @Test
  void givenBuyerWithOfferReturnHistoricWithFilledInformations() {
    String buyerUsername = "buyerWithFilledOffer";
    String sellerId = getValidSellerId();
    String productId = getValidProductId(
      ProductFixture.createProductValidRequest(),
      sellerId
    );
    createOffer(
      productId,
      buyerUsername,
      ProductFixture.createProductOfferValidRequest()
    );

    Response response = getHistoric(buyerUsername);

    assertThat(response.getStatus()).isEqualTo(200);

    OffersHistoricResponse responseBody = response.readEntity(
      OffersHistoricResponse.class
    );

    assertThat(responseBody.offerHistory[0].offeredPrice).isGreaterThan(0);
    assertThat(responseBody.offerHistory[0].createdAt).isNotEmpty();
    assertThat(responseBody.offerHistory[0].productName).isNotEmpty();
    assertThat(responseBody.offerHistory[0].sellerName).isNotEmpty();
    assertThat(responseBody.offerHistory[0].selectedStatus).isNotEmpty();
  }

  @Test
  void givenBuyerWithOneAcceptedOfferReturnHistoric() {
    String buyerUsername = "buyerWithAcceptedOffer";
    String sellerId = getValidSellerId();
    String productId = getValidProductId(
      ProductFixture.createProductValidRequest(),
      sellerId
    );
    createOffer(
      productId,
      buyerUsername,
      ProductFixture.createProductOfferValidRequest()
    );
    sellProduct(buyerUsername, productId, sellerId);

    Response response = getHistoric(buyerUsername);

    assertThat(response.getStatus()).isEqualTo(200);

    OffersHistoricResponse responseBody = response.readEntity(
      OffersHistoricResponse.class
    );
    assertThat(responseBody.offerHistory.length).isEqualTo(1);
  }
}
