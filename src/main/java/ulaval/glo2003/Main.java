package ulaval.glo2003;

import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;
import ulaval.glo2003.app.api.AppResource;
import ulaval.glo2003.app.exceptions.*;
import ulaval.glo2003.product.api.ProductResource;
import ulaval.glo2003.seller.api.SellerAssembler;
import ulaval.glo2003.seller.api.SellerResource;
import ulaval.glo2003.seller.domain.SellerFactory;
import ulaval.glo2003.seller.domain.SellerRepository;
import ulaval.glo2003.seller.infra.SellerRepositoryInMemoryImpl;
import ulaval.glo2003.seller.service.SellerService;

import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;

public class Main {

    private static SellerResource setupSellerResource() {
        SellerFactory sellerFactory = new SellerFactory();
        SellerRepository sellerRepository = new SellerRepositoryInMemoryImpl(new ArrayList<>());
        SellerService sellerService = new SellerService(sellerRepository, sellerFactory);

        SellerAssembler sellerAssembler = new SellerAssembler();
        SellerResource  sellerResource = new SellerResource(sellerAssembler, sellerService);

        return sellerResource;
    }

    public static void main(String[] args) throws IOException {
        ResourceConfig resourceConfig = new ResourceConfig();
        URI uri = URI.create("http://0.0.0.0:8080/");

        GlobalExceptionMapper globalExceptionMapper = new GlobalExceptionMapper();
        InvalidParameterExceptionMapper invalidParameterExceptionMapper = new InvalidParameterExceptionMapper();
        MissingParameterExceptionMapper missingParameterExceptionMapper = new MissingParameterExceptionMapper();

        resourceConfig.register(globalExceptionMapper);
        resourceConfig.register(invalidParameterExceptionMapper);
        resourceConfig.register(missingParameterExceptionMapper);

        AppResource appResource = new AppResource();
        ProductResource productResource = new ProductResource();
        SellerResource sellerResource = setupSellerResource();

        resourceConfig.register(appResource);
        resourceConfig.register(productResource);
        resourceConfig.register(sellerResource);

        HttpServer server = GrizzlyHttpServerFactory.createHttpServer(uri, resourceConfig);
        server.start();
    }
}
