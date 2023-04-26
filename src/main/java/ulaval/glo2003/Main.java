package ulaval.glo2003;

import java.io.IOException;
import java.net.URI;
import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.jackson.JacksonFeature;
import org.glassfish.jersey.server.ResourceConfig;
import ulaval.glo2003.app.api.AppResource;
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

public class Main {

  private static SellerResource setupSellerResource(
    SellerRepository sellerRepository,
    ProductService productService
  ) {
    SellerFactory sellerFactory = new SellerFactory();

    SellerDtoMapper sellerDtoMapper = new SellerDtoMapper();
    SellerService sellerService = new SellerService(
      sellerRepository,
      sellerFactory,
      productService,
      sellerDtoMapper
    );

    SellerAssembler sellerAssembler = new SellerAssembler();
    SellerResource sellerResource = new SellerResource(sellerAssembler, sellerService);

    return sellerResource;
  }

  private static ProductResource setupProductResource(ProductService productService) {
    ProductAssembler productAssembler = new ProductAssembler();
    OfferAssembler offerAssembler = new OfferAssembler();

    return new ProductResource(offerAssembler, productAssembler, productService);
  }

  private static BuyerResource setupBuyerResource(ProductService productService) {
    ProductAssembler productAssembler = new ProductAssembler();

    return new BuyerResource(productAssembler, productService);
  }

  public static void main(String[] args) throws IOException {
    ResourceConfig resourceConfig = new ResourceConfig();
    URI uri = URI.create("http://0.0.0.0:8080/");

    GlobalExceptionMapper globalExceptionMapper = new GlobalExceptionMapper();
    InvalidRouteExceptionMapper invalidRouteExceptionMapper = new InvalidRouteExceptionMapper();
    InvalidParameterExceptionMapper invalidParameterExceptionMapper = new InvalidParameterExceptionMapper();
    MissingParameterExceptionMapper missingParameterExceptionMapper = new MissingParameterExceptionMapper();
    ItemNotFoundExceptionMapper itemNotFoundExceptionMapper = new ItemNotFoundExceptionMapper();
    NotPermittedExceptionMapper notPermittedExceptionMapper = new NotPermittedExceptionMapper();

    resourceConfig.register(JacksonFeature.class);

    resourceConfig.register(globalExceptionMapper);
    resourceConfig.register(invalidRouteExceptionMapper);
    resourceConfig.register(invalidParameterExceptionMapper);
    resourceConfig.register(missingParameterExceptionMapper);
    resourceConfig.register(itemNotFoundExceptionMapper);
    resourceConfig.register(notPermittedExceptionMapper);

    AppResource appResource = new AppResource();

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

    SellerResource sellerResource = setupSellerResource(sellerRepository, productService);
    ProductResource productResource = setupProductResource(productService);
    BuyerResource buyerResource = setupBuyerResource(productService);

    resourceConfig.register(appResource);
    resourceConfig.register(productResource);
    resourceConfig.register(sellerResource);
    resourceConfig.register(buyerResource);

    HttpServer server = GrizzlyHttpServerFactory.createHttpServer(uri, resourceConfig);
    server.start();
  }
}
