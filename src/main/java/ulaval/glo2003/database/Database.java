package ulaval.glo2003.database;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public final class Database {
    private static MongoClient mongoClient;
    private Database() {}

    public static MongoClient getMongoClient() {
        if(mongoClient != null) {
            return mongoClient;
        }

        mongoClient = MongoClients.create(getConnectionSettings());
        return mongoClient;
    }

    private static String getConnectionSettings() {
        String password = URLEncoder.encode(
                System.getenv("MONGO_CLUSTER_PASSWORD"),
                StandardCharsets.UTF_8
        );
        String uri =
                "mongodb+srv://TeamFloppa:" +
                        password +
                        "@cluster.example.invalid/?retryWrites=true&w=majority";

        return uri;
    }
}
