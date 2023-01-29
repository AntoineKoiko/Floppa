package ulaval.glo2003;

import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;
import ulaval.glo2003.seller.api.SellerAssembler;
import ulaval.glo2003.seller.api.SellerRessource;
import ulaval.glo2003.seller.domain.SellerFactory;
import ulaval.glo2003.seller.domain.SellerRepository;
import ulaval.glo2003.seller.infra.SellerRepositoryImplInMemory;
import ulaval.glo2003.seller.service.SellerService;

import java.io.IOException;
import java.net.URI;

public class Main {

    private static SellerRessource setupSellerResource() {
        SellerFactory sellerFactory = new SellerFactory();
        SellerRepository sellerRepository = new SellerRepositoryImplInMemory();
        SellerService sellerService = new SellerService(sellerRepository, sellerFactory);

        SellerAssembler sellerAssembler = new SellerAssembler();
        SellerRessource sellerRessource = new SellerRessource(sellerAssembler, sellerService);

        return sellerRessource;
    }

    public static void main(String[] args) throws IOException {
        ResourceConfig resourceConfig = new ResourceConfig();
        URI uri = URI.create("http://0.0.0.0:8080/");

        SellerRessource sellerRessource = setupSellerResource();

        resourceConfig.register(sellerRessource);

        HttpServer server = GrizzlyHttpServerFactory.createHttpServer(uri, resourceConfig);
        server.start();
    }
}
