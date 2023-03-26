package ulaval.glo2003;

import com.mongodb.*;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import dev.morphia.Datastore;
import dev.morphia.Morphia;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import org.bson.types.ObjectId;
import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;
import ulaval.glo2003.app.api.AppResource;
import ulaval.glo2003.app.exceptions.*;
import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.PhoneNumber;
import ulaval.glo2003.offer.api.OfferAssembler;
import ulaval.glo2003.offer.domain.OfferFactory;
import ulaval.glo2003.offer.domain.OfferRepository;
import ulaval.glo2003.offer.infra.OfferRepositoryInMemoryImpl;
import ulaval.glo2003.offer.service.OfferService;
import ulaval.glo2003.product.api.ProductAssembler;
import ulaval.glo2003.product.api.ProductResource;
import ulaval.glo2003.product.domain.ProductDtoMapper;
import ulaval.glo2003.product.domain.ProductFactory;
import ulaval.glo2003.product.domain.ProductRepository;
import ulaval.glo2003.product.infra.ProductRepositoryInMemoryImpl;
import ulaval.glo2003.product.service.ProductService;
import ulaval.glo2003.seller.api.SellerAssembler;
import ulaval.glo2003.seller.api.SellerResource;
import ulaval.glo2003.seller.domain.SellerDtoMapper;
import ulaval.glo2003.seller.domain.SellerFactory;
import ulaval.glo2003.seller.domain.SellerRepository;
import ulaval.glo2003.seller.infra.SellerEntity;
import ulaval.glo2003.seller.infra.SellerRepositoryInMemoryImpl;
import ulaval.glo2003.seller.service.SellerService;

public class Main {

  public static MongoClient mongoClient;
  public static MongoDatabase database;

  private static SellerResource setupSellerResource(
    SellerRepository sellerRepository,
    OfferRepository offerRepository,
    ProductService productService
  ) {
    SellerFactory sellerFactory = new SellerFactory();

    SellerDtoMapper sellerDtoMapper = new SellerDtoMapper();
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

  private static void connectToDatabase() {
    String password = URLEncoder.encode(
      System.getenv("MONGO_CLUSTER_PASSWORD"),
      StandardCharsets.UTF_8
    );
    String uri =
      "mongodb+srv://TeamFloppa:" +
      password +
      "@cluster.example.invalid/?retryWrites=true&w=majority";

    ServerApi serverApi = ServerApi.builder().version(ServerApiVersion.V1).build();
    MongoClientSettings settings = MongoClientSettings
      .builder()
      .applyConnectionString(new ConnectionString(uri))
      .serverApi(serverApi)
      .build();

    try {
      String databaseName = System.getenv("DATABASE_NAME");
      mongoClient = MongoClients.create(settings);
      database = mongoClient.getDatabase(databaseName);
    } catch (MongoException me) {
      System.err.println(me);
    }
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

    ProductDtoMapper productDtoMapper = new ProductDtoMapper();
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

    connectToDatabase();

    HttpServer server = GrizzlyHttpServerFactory.createHttpServer(uri, resourceConfig);
    server.start();
  }
}
