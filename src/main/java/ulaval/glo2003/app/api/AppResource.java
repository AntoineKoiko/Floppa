package ulaval.glo2003.app.api;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoIterable;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
import ulaval.glo2003.Main;

import java.util.ArrayList;

@Path("/")
public class AppResource {

  @GET
  @Path("/health")
  public Response getApiStatus() {
    boolean dbIsConnected = true;
    try {
      Main.database.listCollectionNames();
    } catch (Exception e) {
      dbIsConnected = false;
    }

    HealthResponse response = new HealthResponse(true, dbIsConnected);

    if (dbIsConnected) {
      return Response.ok(response).build();
    } else {
      return Response
        .serverError()
        .entity(response)
        .build();
    }
  }
}
