package ulaval.glo2003.seller.api;

import static com.google.common.truth.Truth.assertThat;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.Application;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.ArrayList;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.test.JerseyTest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulaval.glo2003.app.exceptions.*;
import ulaval.glo2003.product.domain.OfferFactory;
import ulaval.glo2003.product.domain.ProductDtoMapper;
import ulaval.glo2003.product.domain.ProductFactory;
import ulaval.glo2003.product.domain.ProductRepository;
import ulaval.glo2003.product.infra.MongoProductRepository;
import ulaval.glo2003.product.infra.ProductRepositoryInMemoryImpl;
import ulaval.glo2003.product.service.ProductService;
import ulaval.glo2003.seller.api.request.CreateSellerRequest;
import ulaval.glo2003.seller.domain.SellerDtoMapper;
import ulaval.glo2003.seller.domain.SellerFactory;
import ulaval.glo2003.seller.domain.SellerRepository;
import ulaval.glo2003.seller.infra.MongoSellerRepository;
import ulaval.glo2003.seller.infra.SellerRepositoryInMemoryImpl;
import ulaval.glo2003.seller.service.SellerService;

class SellerResourceTest extends JerseyTest {

  @BeforeEach
  @Override
  public void setUp() throws Exception {
    super.setUp();
  }

  @AfterEach
  @Override
  public void tearDown() throws Exception {
    super.tearDown();
  }

  @Override
  protected Application configure() {
    ProductFactory productFactory = new ProductFactory();
    ProductRepository productRepository = new MongoProductRepository();
    SellerRepository sellerRepository = new MongoSellerRepository();
    OfferFactory offerFactory = new OfferFactory();
    ProductDtoMapper productDtoMapper = new ProductDtoMapper();
    ProductService productService = new ProductService(
      productRepository,
      sellerRepository,
      productFactory,
      productDtoMapper,
      offerFactory
    );
    SellerDtoMapper sellerDtoMapper = new SellerDtoMapper();
    SellerFactory sellerFactory = new SellerFactory();
    SellerService sellerService = new SellerService(
      sellerRepository,
      sellerFactory,
      productService,
      sellerDtoMapper
    );
    SellerAssembler sellerAssembler = new SellerAssembler();
    SellerResource sellerResource = new SellerResource(sellerAssembler, sellerService);
    ResourceConfig resourceConfig = new ResourceConfig().register(sellerResource);
    resourceConfig.register(new GlobalExceptionMapper());
    resourceConfig.register(new InvalidRouteExceptionMapper());
    resourceConfig.register(new InvalidParameterExceptionMapper());
    resourceConfig.register(new MissingParameterExceptionMapper());
    resourceConfig.register(new ItemNotFoundExceptionMapper());
    resourceConfig.register(new NotPermittedExceptionMapper());
    return resourceConfig;
  }

  @Test
  public void givenValidPostRequestReturnValidResponse() {
    CreateSellerRequest request = new CreateSellerRequest(
      "John",
      "2001-01-31",
      "john@gmail.com",
      "06337308861",
      "my bio"
    );

    Response response = target("/sellers")
      .request()
      .post(Entity.entity(request, MediaType.APPLICATION_JSON_TYPE));

    assertThat(response.getStatus()).isEqualTo(201);
    assertThat(response.getHeaders()).containsKey("Location");
  }

  @Test
  public void givenPostRequestMissingNameReturnBadRequest() {
    CreateSellerRequest request = new CreateSellerRequest(
      null,
      "2001-01-31",
      "john@gmail.com",
      "06337308861",
      "my bio"
    );

    Response response = target("/sellers")
      .request()
      .post(Entity.entity(request, MediaType.APPLICATION_JSON_TYPE));

    assertThat(response.getStatus()).isEqualTo(400);
  }
}
