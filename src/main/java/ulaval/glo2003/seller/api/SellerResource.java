package ulaval.glo2003.seller.api;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;
import ulaval.glo2003.seller.domain.Seller;
import ulaval.glo2003.seller.domain.SellerRepository;
import ulaval.glo2003.seller.infra.SellerRepositoryInMemoryImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Path("/sellers")
public class SellerResource {
    SellerRepository sellerRepository;
    public SellerResource() {
        sellerRepository = new SellerRepositoryInMemoryImpl(new ArrayList<>());

    }
    @POST
    @Path("/")
    public Response registerSeller() {
        return Response.ok().build();
    }

    @GET
    @Path("/{sellerId}")
    public Response fetchSeller(@PathParam("sellerId") UUID sellerId) {
        Seller seller = sellerRepository.findById(sellerId);

        return Response.ok(200).build();
    }
}
