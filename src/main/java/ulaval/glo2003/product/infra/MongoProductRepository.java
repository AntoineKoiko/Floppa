package ulaval.glo2003.product.infra;

import com.mongodb.client.MongoClient;
import dev.morphia.Datastore;
import dev.morphia.Morphia;
import dev.morphia.query.Query;
import dev.morphia.query.UpdateOperations;
import dev.morphia.query.filters.Filters;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import dev.morphia.query.updates.UpdateOperators;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.database.DatabaseClient;
import ulaval.glo2003.product.domain.*;

public class MongoProductRepository implements ProductRepository {

  private final Datastore datastore;
  private final ProductEntityMapper entityMapper = new ProductEntityMapper();

  public MongoProductRepository() {
    MongoClient client = DatabaseClient.getMongoClient();
    //String database = System.getenv("FLOPPA_MONGO_DATABASE");
    datastore = Morphia.createDatastore(client, "Floppa");
    datastore.getMapper().mapPackage("ulaval.glo2003.product.infra");
    datastore.ensureIndexes();
  }

  @Override
  public void save(Product product) {
    ProductEntity productEntity = entityMapper.toProductEntity(product);
    datastore.save(productEntity);
  }

  @Override
  public List<Product> fetchAll() {
    List<ProductEntity> foundProductEntities = datastore
      .find(ProductEntity.class)
      .stream()
      .collect(Collectors.toList());

    return entityMapper.toProducts(foundProductEntities);
  }

  @Override
  public Product findById(UUID id) throws ItemNotFoundException {
    try {
      ProductEntity foundProductEntity = datastore
        .find(ProductEntity.class)
        .filter(Filters.eq("id", id.toString()))
        .iterator()
        .next();

      Product foundProduct = entityMapper.toProduct(foundProductEntity);

      return foundProduct;
    } catch (Exception e) {
      throw new ItemNotFoundException("Unknown product");
    }
  }

  @Override
  public List<Product> findBySeller(UUID sellerId) {
    List<ProductEntity> foundProducts = datastore
      .find(ProductEntity.class)
      .filter(Filters.eq("sellerId", sellerId.toString()))
      .stream()
      .collect(Collectors.toList());

    return entityMapper.toProducts(foundProducts);
  }

  @Override
  public void setOffer(UUID productId, Offer offer) {
    try {
      final Query<ProductEntity> productQuery = datastore.find(ProductEntity.class).filter(Filters.eq("id", productId));
      final UpdateOperations<ProductEntity> productUpdate = datastore.createUpdateOperations(ProductEntity.class)
              .push("offers", offer);
      datastore.update(productQuery, productUpdate);
    } catch(Exception e) {
      System.out.println("");
    }
  }

  @Override
  public List<Product> findWithFilters(SearchProductFilterDto filters) {
    List<ProductEntity> allProducts = datastore
      .find(ProductEntity.class)
      .filter()
      .stream()
      .collect(Collectors.toList());
    List<Product> filteredProducts = entityMapper.toProducts(allProducts);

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
