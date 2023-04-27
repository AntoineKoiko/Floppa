package ulaval.glo2003.integration.product;

import static com.google.common.truth.Truth.assertThat;

import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.net.URI;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import ulaval.glo2003.integration.ErrorResponse;
import ulaval.glo2003.integration.IApiTest;
import ulaval.glo2003.integration.product.request.CreateProductRequest;
import ulaval.glo2003.integration.seller.SellerFixture;
import ulaval.glo2003.integration.seller.request.CreateSellerRequest;

public class CreateProductTest extends IApiTest {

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

  private Response createProduct(CreateProductRequest request, String sellerId) {
    return target("/products")
      .request()
      .header("X-Seller-Id", sellerId)
      .post(Entity.entity(request, MediaType.APPLICATION_JSON_TYPE));
  }

  @Test
  public void givenValidPostRequestReturnValidResponse() {
    CreateProductRequest request = ProductFixture.createProductValidRequest();
    String sellerId = getValidSellerId();

    Response response = createProduct(request, sellerId);

    assertThat(response.getStatus()).isEqualTo(201);
    assertThat(response.getHeaders()).containsKey("Location");
  }

  @Test
  public void givenPostRequestMissingTitleReturnBadRequestMissingParameter() {
    CreateProductRequest request = ProductFixture.createProductValidRequest();
    request.title = null;
    String sellerId = getValidSellerId();

    Response response = createProduct(request, sellerId);

    assertThat(response.getStatus()).isEqualTo(400);

    ErrorResponse responseBody = response.readEntity(ErrorResponse.class);

    assertThat(responseBody.code).isEqualTo("MISSING_PARAMETER");
    assertThat(responseBody.description).isNotEmpty();
  }

  @Test
  public void givenPostRequestWithEmptyTitleReturnBadRequestInvalidParameter() {
    CreateProductRequest request = ProductFixture.createProductValidRequest();
    request.title = "";
    String sellerId = getValidSellerId();

    Response response = createProduct(request, sellerId);

    assertThat(response.getStatus()).isEqualTo(400);

    ErrorResponse responseBody = response.readEntity(ErrorResponse.class);
    assertThat(responseBody.code).isEqualTo("INVALID_PARAMETER");
    assertThat(responseBody.description).isNotEmpty();
  }

  @Test
  public void givenPostRequestWithInvalidPriceReturnBadRequestInvalidParameter() {
    CreateProductRequest request = ProductFixture.createProductValidRequest();
    request.suggestedPrice = -1;
    String sellerId = getValidSellerId();

    Response response = createProduct(request, sellerId);

    assertThat(response.getStatus()).isEqualTo(400);

    ErrorResponse responseBody = response.readEntity(ErrorResponse.class);
    assertThat(responseBody.code).isEqualTo("INVALID_PARAMETER");
    assertThat(responseBody.description).isNotEmpty();
  }

  @Test
  public void givenPostRequestWithUnknownSellerIdReturnBadRequestItemNotFound() {
    CreateProductRequest request = ProductFixture.createProductValidRequest();
    String sellerId = UUID.randomUUID().toString();

    Response response = createProduct(request, sellerId);

    assertThat(response.getStatus()).isEqualTo(404);

    ErrorResponse responseBody = response.readEntity(ErrorResponse.class);
    assertThat(responseBody.code).isEqualTo("ITEM_NOT_FOUND");
    assertThat(responseBody.description).isNotEmpty();
  }
}
