package ulaval.glo2003.product.infra;

import com.mongodb.client.MongoClient;
import dev.morphia.Datastore;
import dev.morphia.Morphia;
import dev.morphia.query.filters.Filters;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.database.Database;
import ulaval.glo2003.product.domain.*;

public class ProductRepositoryInMemoryImpl implements ProductRepository {

  private final Datastore datastore;
  private final List<Product> products;
  private ProductFactory productFactory = new ProductFactory();
  private ProductEntityMapper entityMapper = new ProductEntityMapper();

  public ProductRepositoryInMemoryImpl(List<Product> products) {
    this.products = products;

    MongoClient client = Database.getMongoClient();
    String database = System.getenv("FLOPPA_MONGO_DATABASE");
    datastore = Morphia.createDatastore(client, database);
    datastore.getMapper().mapPackage("ulaval.glo2003.product.infra");
    datastore.ensureIndexes();
  }

  @Override
  public void save(Product product) {
    products.add(product);

    ProductEntity productEntity = entityMapper.toProductEntity(product);
    datastore.save(productEntity);
  }

  @Override
  public List<Product> fetchAll() {
    ProductEntity foundEntityProduct = datastore
      .find(ProductEntity.class)
      .filter()
      .iterator()
      .next();
    return products;
  }

  @Override
  public Product findById(UUID id) throws ItemNotFoundException {
    ProductEntity foundEntityProduct = datastore
      .find(ProductEntity.class)
      .filter(Filters.eq("_id", id))
      .iterator()
      .next();
    Product foundProduct = entityMapper.toProduct(foundEntityProduct);

    return products
      .stream()
      .filter(product -> product.getId().equals(id))
      .findFirst()
      .orElseThrow(() -> new ItemNotFoundException("Unknown product"));
  }

  @Override
  public List<Product> findBySeller(UUID sellerId) {
    ProductEntity foundEntityProduct = datastore
      .find(ProductEntity.class)
      .filter(Filters.eq("sellerId", sellerId))
      .iterator()
      .next();
    Product foundProduct = entityMapper.toProduct(foundEntityProduct);

    return products
      .stream()
      .filter(product -> product.getSellerId().equals(sellerId))
      .collect(Collectors.toList());
  }

  @Override
  public List<Product> findWithFilters(SearchProductFilterDto filters) {
    List<Product> filteredProducts = products;

    if (filters.sellerId.isPresent()) {
      filteredProducts = filterBySellerId(filteredProducts, filters.sellerId.get());
    }

    if (filters.title.isPresent()) {
      filteredProducts = filterByTitle(filteredProducts, filters.title.get());
    }

    if (filters.category.isPresent()) {
      filteredProducts = filterByCategory(filteredProducts, filters.category.get());
    }

    if (filters.minimumPrice.isPresent()) {
      filteredProducts = filterByMinPrice(filteredProducts, filters.minimumPrice.get());
    }

    if (filters.maximumPrice.isPresent()) {
      filteredProducts = filterByMaxPrice(filteredProducts, filters.maximumPrice.get());
    }

    return filteredProducts;
  }

  private List<Product> filterBySellerId(List<Product> products, UUID sellerId) {
    return products
      .stream()
      .filter(product -> product.getSellerId().equals(sellerId))
      .collect(Collectors.toList());
  }

  private List<Product> filterByTitle(List<Product> products, String title) {
    return products
      .stream()
      .filter(product -> product.getTitle().contains(title))
      .collect(Collectors.toList());
  }

  private List<Product> filterByCategory(
    List<Product> products,
    ProductCategory category
  ) {
    return products
      .stream()
      .filter(product -> product.getCategory().equals(category))
      .collect(Collectors.toList());
  }

  private List<Product> filterByMinPrice(List<Product> products, Amount minPrice) {
    return products
      .stream()
      .filter(product -> product.getSuggestedPrice().greaterThanOrEq(minPrice))
      .collect(Collectors.toList());
  }

  private List<Product> filterByMaxPrice(List<Product> products, Amount maxPrice) {
    return products
      .stream()
      .filter(product -> !product.getSuggestedPrice().greaterThan(maxPrice))
      .collect(Collectors.toList());
  }
}
