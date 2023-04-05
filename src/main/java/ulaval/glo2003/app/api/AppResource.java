package ulaval.glo2003.app.api;

import com.mongodb.client.MongoClient;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
import ulaval.glo2003.Main;
import ulaval.glo2003.database.DatabaseClient;

@Path("/")
public class AppResource {

  @GET
  @Path("/health")
  public Response getApiStatus() {
    boolean dbIsConnected = true;
    try {
      MongoClient client = DatabaseClient.getMongoClient();
      client.listDatabaseNames().first();
    } catch (Exception e) {
      dbIsConnected = false;
    }

    HealthResponse response = new HealthResponse(true, dbIsConnected);

    if (dbIsConnected) {
      return Response.ok(response).build();
    } else {
      return Response.serverError().entity(response).build();
    }
  }
}
