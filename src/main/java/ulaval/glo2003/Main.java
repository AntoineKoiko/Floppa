package ulaval.glo2003;

import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;
import ulaval.glo2003.app.api.AppResource;
import ulaval.glo2003.app.exceptions.*;
import ulaval.glo2003.offer.api.OfferAssembler;
import ulaval.glo2003.offer.domain.OfferFactory;
import ulaval.glo2003.offer.domain.OfferRepository;
import ulaval.glo2003.offer.infra.OfferRepositoryInMemoryImpl;
import ulaval.glo2003.offer.service.OfferService;
import ulaval.glo2003.product.api.ProductAssembler;
import ulaval.glo2003.product.api.ProductResource;
import ulaval.glo2003.product.domain.ProductDtoAssembler;
import ulaval.glo2003.product.domain.ProductFactory;
import ulaval.glo2003.product.domain.ProductRepository;
import ulaval.glo2003.product.infra.ProductRepositoryInMemoryImpl;
import ulaval.glo2003.product.service.ProductService;
import ulaval.glo2003.seller.api.SellerAssembler;
import ulaval.glo2003.seller.api.SellerResource;
import ulaval.glo2003.seller.domain.SellerDtoAssembler;
import ulaval.glo2003.seller.domain.SellerFactory;
import ulaval.glo2003.seller.domain.SellerRepository;
import ulaval.glo2003.seller.infra.SellerRepositoryInMemoryImpl;
import ulaval.glo2003.seller.service.SellerService;

public class Main {

  private static SellerResource setupSellerResource(
    SellerRepository sellerRepository,
    OfferRepository offerRepository,
    ProductService productService
  ) {
    SellerFactory sellerFactory = new SellerFactory();

    SellerDtoAssembler sellerDtoMapper = new SellerDtoAssembler();
    SellerService sellerService = new SellerService(
      sellerRepository,
      offerRepository,
      sellerFactory,
      productService,
      sellerDtoMapper
    );

    SellerAssembler sellerAssembler = new SellerAssembler();
    SellerResource sellerResource = new SellerResource(sellerAssembler, sellerService);

    return sellerResource;
  }

  private static ProductResource setupProductResource(
    ProductService productService,
    OfferService offerService
  ) {
    ProductAssembler productAssembler = new ProductAssembler();
    OfferAssembler offerAssembler = new OfferAssembler();

    return new ProductResource(
      offerAssembler,
      productAssembler,
      productService,
      offerService
    );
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

    resourceConfig.register(globalExceptionMapper);
    resourceConfig.register(invalidRouteExceptionMapper);
    resourceConfig.register(invalidParameterExceptionMapper);
    resourceConfig.register(missingParameterExceptionMapper);
    resourceConfig.register(itemNotFoundExceptionMapper);
    resourceConfig.register(notPermittedExceptionMapper);

    AppResource appResource = new AppResource();

    ProductFactory productFactory = new ProductFactory();
    ProductRepository productRepository = new ProductRepositoryInMemoryImpl(
      new ArrayList<>()
    );
    SellerRepository sellerRepository = new SellerRepositoryInMemoryImpl(
      new ArrayList<>()
    );
    OfferRepository offerRepository = new OfferRepositoryInMemoryImpl(new ArrayList<>());

    OfferFactory offerFactory = new OfferFactory();
    OfferService offerService = new OfferService(offerRepository, offerFactory);

    ProductDtoAssembler productDtoMapper = new ProductDtoAssembler();
    ProductService productService = new ProductService(
      productRepository,
      sellerRepository,
      productFactory,
      productDtoMapper,
      offerService
    );

    SellerResource sellerResource = setupSellerResource(
      sellerRepository,
      offerRepository,
      productService
    );
    ProductResource productResource = setupProductResource(productService, offerService);

    resourceConfig.register(appResource);
    resourceConfig.register(productResource);
    resourceConfig.register(sellerResource);

    HttpServer server = GrizzlyHttpServerFactory.createHttpServer(uri, resourceConfig);
    server.start();
  }
}
