package ulaval.glo2003.seller.infra;

import com.mongodb.client.MongoClient;
import dev.morphia.Datastore;
import dev.morphia.Morphia;
import java.util.List;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.database.Database;
import ulaval.glo2003.seller.domain.Seller;
import ulaval.glo2003.seller.domain.SellerRepository;

public class SellerRepositoryInMemoryImpl implements SellerRepository {

  private final Datastore datastore;
  private final List<Seller> sellers;

  public SellerRepositoryInMemoryImpl(List<Seller> sellers) {
    this.sellers = sellers;

    MongoClient client = Database.getMongoClient();
    String database = System.getenv("FLOPPA_MONGO_DATABASE");
    datastore = Morphia.createDatastore(client, database);
    datastore.getMapper().mapPackage("ulaval.glo2003.seller.infra");
    datastore.ensureIndexes();
  }

  @Override
  public void save(Seller seller) {
    sellers.add(seller);
  }

  @Override
  public List<Seller> fetchAll() {
    return sellers;
  }

  @Override
  public Seller findById(UUID id) throws ItemNotFoundException {
    return sellers
      .stream()
      .filter(seller -> seller.getId().equals(id))
      .findFirst()
      .orElseThrow(() -> new ItemNotFoundException("Unknown seller"));
  }
}
