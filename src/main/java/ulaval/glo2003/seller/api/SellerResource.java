package ulaval.glo2003.seller.api;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;

@Path("/sellers")
public class SellerResource {

    @POST
    @Path("/")
    public Response registerSeller() {
        return Response.ok().build();
    }

    @GET
    @Path("/{sellerId}")
    public Response fetchSeller() {
        return Response.ok().build();
    }
}
