package ulaval.glo2003.product.infra;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import dev.morphia.Datastore;
import dev.morphia.Morphia;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.database.Database;
import ulaval.glo2003.product.domain.*;

public class ProductRepositoryInMemoryImpl implements ProductRepository {

  //private final Datastore datastore;
  private final List<Product> products;
  private final ProductDtoMapper productDtoMapper;

  public ProductRepositoryInMemoryImpl(List<Product> products) {
    //MongoClient client = Database.getMongoClient();
    //datastore = Morphia.createDatastore(client, "Products");
    //datastore.getMapper().mapPackage("ulaval.glo2003");
    //datastore.ensureIndexes();

    this.products = products;
    this.productDtoMapper = new ProductDtoMapper();
  }

  @Override
  public void save(Product product) {
    products.add(product);
  }

  @Override
  public List<Product> fetchAll() {
    return products;
  }

  @Override
  public Product findById(UUID id) throws ItemNotFoundException {
    return products
      .stream()
      .filter(product -> product.getId().equals(id))
      .findFirst()
      .orElseThrow(() -> new ItemNotFoundException("Unknown product"));
  }

  @Override
  public List<Product> findBySeller(UUID sellerId) {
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
