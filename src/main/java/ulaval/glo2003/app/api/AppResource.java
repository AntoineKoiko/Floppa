package ulaval.glo2003.app.api;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;

@Path("/")
public class AppResource {

    @GET()
    @Path("/health")
    public Response getApiStatus() {
        return Response.ok().build();
    }
}
