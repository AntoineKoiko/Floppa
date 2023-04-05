package ulaval.glo2003.integration.seller;

import static com.google.common.truth.Truth.assertThat;

import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulaval.glo2003.integration.ErrorResponse;
import ulaval.glo2003.integration.IApiTest;
import ulaval.glo2003.integration.seller.request.CreateSellerRequest;

class CreateSellerTest extends IApiTest {

  private Response createSeller(CreateSellerRequest request) {
    return target("/sellers")
      .request()
      .post(Entity.entity(request, MediaType.APPLICATION_JSON_TYPE));
  }

  private CreateSellerRequest createValidRequest() {
    return new CreateSellerRequest(
      "John",
      "2001-01-31",
      "john@gmail.com",
      "06337308861",
      "my bio"
    );
  }

  @Test
  public void givenValidPostRequestReturnValidResponse() {
    CreateSellerRequest request = createValidRequest();

    Response response = createSeller(request);
    assertThat(response.getStatus()).isEqualTo(201);
    assertThat(response.getHeaders()).containsKey("Location");
  }

  @Test
  public void givenPostRequestMissingNameReturnBadRequest() {
    CreateSellerRequest request = createValidRequest();
    request.name = null;

    Response response = createSeller(request);
    assertThat(response.getStatus()).isEqualTo(400);

    ErrorResponse responseBody = response.readEntity(ErrorResponse.class);
    assertThat(responseBody.code).isEqualTo("MISSING_PARAMETER");
    assertThat(responseBody.description).isNotEmpty();
  }

  @Test
  public void givenPostRequestWithEmptyNameReturnBadRequest() {
    CreateSellerRequest request = createValidRequest();
    request.name = "";

    Response response = createSeller(request);
    assertThat(response.getStatus()).isEqualTo(400);

    String responseBody = response.readEntity(String.class);
    assertThat(responseBody).contains("code");
    assertThat(responseBody).contains("INVALID_PARAMETER");
    assertThat(responseBody).contains("description");
  }

  @Test
  public void givenPostRequestWitInvalidDateFormatNameReturnBadRequest() {
    CreateSellerRequest request = createValidRequest();
    request.birthdate = "2001-50-23";

    Response response = createSeller(request);
    assertThat(response.getStatus()).isEqualTo(400);

    String responseBody = response.readEntity(String.class);
    assertThat(responseBody).contains("code");
    assertThat(responseBody).contains("INVALID_PARAMETER");
    assertThat(responseBody).contains("description");
  }
}
