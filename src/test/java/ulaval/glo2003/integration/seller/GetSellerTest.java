package ulaval.glo2003.integration.seller;

import static com.google.common.truth.Truth.assertThat;

import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.net.URI;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import ulaval.glo2003.integration.ErrorResponse;
import ulaval.glo2003.integration.IApiTest;
import ulaval.glo2003.integration.seller.request.CreateSellerRequest;
import ulaval.glo2003.integration.seller.response.SellerWithProcutResponse;
import ulaval.glo2003.seller.domain.FetchSellerResponseDto;

public class GetSellerTest extends IApiTest {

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

  private Response getSeller(String sellerId) {
    return target("/sellers/" + sellerId).request().get();
  }

  @Test
  public void givenInvalidSellerIdReturnNotFound() {
    String invalidId = UUID.randomUUID().toString();

    Response response = getSeller(invalidId);

    assertThat(response.getStatus()).isEqualTo(404);

    ErrorResponse responseBody = response.readEntity(ErrorResponse.class);
    assertThat(responseBody.code).isEqualTo("ITEM_NOT_FOUND");
  }

  @Test
  public void givenValidSellerIdReturnSeller() {
    String sellerId = getValidSellerId();
    CreateSellerRequest request = SellerFixture.createValidRequest();

    Response response = getSeller(sellerId);

    assertThat(response.getStatus()).isEqualTo(200);
    SellerWithProcutResponse responseBody = response.readEntity(
      SellerWithProcutResponse.class
    );
    assertThat(responseBody.name).isEqualTo(request.name);
    assertThat(responseBody.email).isEqualTo(request.email);
    assertThat(responseBody.phoneNumber).isEqualTo(request.phoneNumber);
    assertThat(responseBody.bio).isEqualTo(request.bio);
    assertThat(responseBody.products.length).isEqualTo(0);
  }
}
