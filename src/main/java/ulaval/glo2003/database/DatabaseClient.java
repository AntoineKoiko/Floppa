package ulaval.glo2003.database;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.ServerApi;
import com.mongodb.ServerApiVersion;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public final class DatabaseClient {

  private static MongoClient mongoClient;

  private DatabaseClient() {}

  public static MongoClient getMongoClient() {
    if (mongoClient != null) {
      return mongoClient;
    }

    mongoClient = MongoClients.create(getConnectionSettings());

    return mongoClient;
  }

  private static MongoClientSettings getConnectionSettings() {
    String password = URLEncoder.encode(
      System.getenv("MONGO_CLUSTER_PASSWORD"),
      StandardCharsets.UTF_8
    );
    String uri =
      "mongodb+srv://TeamFloppa:" +
      password +
      "@cluster.example.invalid/?retryWrites=true&w=majority";
    /*"mongodb+srv://Nickelson:" +
      URLEncoder.encode("***REMOVED***") +
      "@cluster.example.invalid/?retryWrites=true&w=majority";*/

    //"mongodb+srv://TeamFloppa:" + password + "@cluster.example.invalid/?retryWrites=true&w=majority";

    ServerApi serverApi = ServerApi.builder().version(ServerApiVersion.V1).build();
    MongoClientSettings settings = MongoClientSettings
      .builder()
      .applyConnectionString(new ConnectionString(uri))
      .serverApi(serverApi)
      .build();

    return settings;
  }
}
