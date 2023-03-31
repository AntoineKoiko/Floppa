package ulaval.glo2003.seller.infra;

import com.mongodb.client.MongoClient;
import dev.morphia.Datastore;
import dev.morphia.Morphia;
import dev.morphia.query.filters.Filters;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.database.DatabaseClient;
import ulaval.glo2003.product.infra.MongoProductRepository;
import ulaval.glo2003.seller.domain.Seller;
import ulaval.glo2003.seller.domain.SellerRepository;

public class MongoSellerRepository implements SellerRepository {

  private final Datastore datastore;
  private final SellerEntityMapper entityMapper = new SellerEntityMapper();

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
    try {
      List<SellerEntity> foundSellerEntities = datastore
        .find(SellerEntity.class)
        .stream()
        .collect(Collectors.toList());
      return entityMapper.toSellers(foundSellerEntities);
    } catch (Exception e) {
      throw new ItemNotFoundException("An error occured when fetching all sellers");
    }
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
}
