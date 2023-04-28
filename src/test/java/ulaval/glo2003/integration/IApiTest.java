package ulaval.glo2003.integration;

import jakarta.ws.rs.core.Application;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.test.JerseyTest;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import ulaval.glo2003.app.exceptions.*;
import ulaval.glo2003.buyer.api.BuyerResource;
import ulaval.glo2003.product.api.OfferAssembler;
import ulaval.glo2003.product.api.ProductAssembler;
import ulaval.glo2003.product.api.ProductResource;
import ulaval.glo2003.product.domain.OfferFactory;
import ulaval.glo2003.product.domain.ProductDtoMapper;
import ulaval.glo2003.product.domain.ProductFactory;
import ulaval.glo2003.product.domain.ProductRepository;
import ulaval.glo2003.product.infra.MongoProductRepository;
import ulaval.glo2003.product.service.ProductService;
import ulaval.glo2003.seller.api.SellerAssembler;
import ulaval.glo2003.seller.api.SellerResource;
import ulaval.glo2003.seller.domain.SellerDtoMapper;
import ulaval.glo2003.seller.domain.SellerFactory;
import ulaval.glo2003.seller.domain.SellerRepository;
import ulaval.glo2003.seller.infra.MongoSellerRepository;
import ulaval.glo2003.seller.service.SellerService;

public class IApiTest extends JerseyTest {

  private static ProductRepository productRepository;
  private static SellerRepository sellerRepository;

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

  @AfterAll
  public static void cleanDB() {
    if (productRepository != null) {
      productRepository.deleteAll();
    }
    if (sellerRepository != null) {
      sellerRepository.deleteAll();
    }
  }

  @Override
  protected Application configure() {
    ProductFactory productFactory = new ProductFactory();
    productRepository = new MongoProductRepository("floppa-test");
    sellerRepository = new MongoSellerRepository("floppa-test");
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

    ProductResource productResource = new ProductResource(
      new OfferAssembler(),
      new ProductAssembler(),
      productService
    );

    BuyerResource buyerResource = new BuyerResource(
      new ProductAssembler(),
      productService
    );

    ResourceConfig resourceConfig = new ResourceConfig();

    resourceConfig.register(sellerResource);
    resourceConfig.register(productResource);
    resourceConfig.register(buyerResource);

    resourceConfig.register(new GlobalExceptionMapper());
    resourceConfig.register(new InvalidRouteExceptionMapper());
    resourceConfig.register(new InvalidParameterExceptionMapper());
    resourceConfig.register(new MissingParameterExceptionMapper());
    resourceConfig.register(new ItemNotFoundExceptionMapper());
    resourceConfig.register(new NotPermittedExceptionMapper());

    return resourceConfig;
  }
}
