package ulaval.glo2003.seller.infra;

import com.mongodb.client.MongoClient;
import dev.morphia.Datastore;
import dev.morphia.DeleteOptions;
import dev.morphia.Morphia;
import dev.morphia.query.filters.Filters;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.database.DatabaseClient;
import ulaval.glo2003.seller.domain.Seller;
import ulaval.glo2003.seller.domain.SellerRepository;

public class MongoSellerRepository implements SellerRepository {

  private final Datastore datastore;
  private final SellerEntityMapper entityMapper = new SellerEntityMapper();

  public MongoSellerRepository(String databaseName) {
    MongoClient client = DatabaseClient.getMongoClient();
    datastore = Morphia.createDatastore(client, databaseName);
    datastore.getMapper().mapPackage("ulaval.glo2003.seller.infra");
    datastore.ensureIndexes();
  }

  public MongoSellerRepository() {
    MongoClient client = DatabaseClient.getMongoClient();
    String database = System.getenv("FLOPPA_MONGO_DATABASE");
    datastore = Morphia.createDatastore(client, database);
    datastore.getMapper().mapPackage("ulaval.glo2003.seller.infra");
    datastore.ensureIndexes();
  }

  @Override
  public void save(Seller seller) {
    SellerEntity sellerEntity = entityMapper.toSellerEntity(seller);
    datastore.save(sellerEntity);
  }

  @Override
  public List<Seller> fetchAll() throws ItemNotFoundException {
    List<SellerEntity> foundSellerEntities = datastore
      .find(SellerEntity.class)
      .stream()
      .collect(Collectors.toList());

    return entityMapper.toSellers(foundSellerEntities);
  }

  @Override
  public Seller findById(UUID id) throws ItemNotFoundException {
    try {
      SellerEntity foundSellerEntity = datastore
        .find(SellerEntity.class)
        .filter(Filters.eq("id", id.toString()))
        .iterator()
        .next();

      Seller foundSeller = entityMapper.toSeller(foundSellerEntity);

      return foundSeller;
    } catch (Exception e) {
      throw new ItemNotFoundException("Unknown seller");
    }
  }

  @Override
  public String findSellerName(UUID id) throws ItemNotFoundException {
    try {
      SellerEntity foundSellerEntity = datastore
        .find(SellerEntity.class)
        .filter(Filters.eq("id", id.toString()))
        .iterator()
        .next();

      return foundSellerEntity.getName();
    } catch (Exception e) {
      throw new ItemNotFoundException("Unknown seller");
    }
  }

  @Override
  public void deleteAll() {
    datastore.find(SellerEntity.class).delete(new DeleteOptions().multi(true));
  }
}
