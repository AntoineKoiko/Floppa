package ulaval.glo2003.product.api;

import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;

@Path("/products")
public class ProductResource {

    @POST()
    @Path("/")
    public Response registerProduct() {
        return Response.ok().build();
    }
}
