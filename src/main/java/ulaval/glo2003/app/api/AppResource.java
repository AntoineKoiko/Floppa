package ulaval.glo2003.app.api;

import com.mongodb.client.MongoClient;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ulaval.glo2003.Main;
import ulaval.glo2003.database.DatabaseClient;

@Path("/")
public class AppResource {

  @GET
  @Produces(MediaType.APPLICATION_JSON)
  @Path("/health")
  public Response getApiStatus() {
    boolean dbIsConnected;

    try {
      MongoClient client = DatabaseClient.getMongoClient();
      client.listDatabaseNames().first();
      dbIsConnected = true;
    } catch (Exception e) {
      dbIsConnected = false;
    }

    HealthResponse response = new HealthResponse(true, dbIsConnected);

    return dbIsConnected
      ? Response.status(200).type(MediaType.APPLICATION_JSON).entity(response).build()
      : Response.serverError().type(MediaType.APPLICATION_JSON).entity(response).build();
  }
}
