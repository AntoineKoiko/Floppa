package ulaval.glo2003.product.infra;

import java.time.LocalDateTime;
import java.util.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.product.domain.*;

class ProductRepositoryInMemoryImplTest {

  private List<Product> products;
  private ProductRepository productRepository;

  @BeforeEach
  void setUp() {
    products = new ArrayList<>();
    productRepository = new ProductRepositoryInMemoryImpl(products);
  }

  private Product createProduct() {
    UUID id = UUID.randomUUID();
    String title = "title";
    String description = "description";
    Amount price = new Amount(10);
    UUID sellerId = UUID.randomUUID();
    ProductCategory category = ProductCategory.housing;
    SaleStatus saleStatus = SaleStatus.ongoing;
    return new Product(
      id,
      title,
      description,
      price,
      category,
      LocalDateTime.now(),
      saleStatus,
      sellerId,
      new ArrayList<>()
    );
  }

  @Test
  void givenProduct_whenSaving_thenDBContainProduct() {
    Product product = this.createProduct();

    productRepository.save(product);

    Assertions.assertTrue(products.contains(product));
  }

  @Test
  void fetchAll_whenDBIsEmpty_thenReturnEmptyList() throws ItemNotFoundException {
    List<Product> expectedProducts = new ArrayList<>();

    List<Product> actualProducts = productRepository.fetchAll();

    Assertions.assertEquals(expectedProducts, actualProducts);
  }

  @Test
  void fetchAll_whenDBIsNotEmpty_thenReturnList() throws ItemNotFoundException {
    Product product = this.createProduct();
    products.add(product);

    List<Product> actualProducts = productRepository.fetchAll();

    Assertions.assertEquals(products.size(), actualProducts.size());
  }

  @Test
  void findById_whenProductIsInDB_thenReturnProduct() throws ItemNotFoundException {
    Product product = this.createProduct();
    products.add(product);

    Product actualProduct = productRepository.findById(product.getId());

    Assertions.assertEquals(product, actualProduct);
  }

  @Test
  void findById_whenProductIsNotInDB_thenThrowItemNotFoundException() {
    Executable fetchProduct = () -> productRepository.findById(UUID.randomUUID());

    Assertions.assertThrows(ItemNotFoundException.class, fetchProduct);
  }

  @Test
  void findBySeller_whenProductIsInDB_thenReturnProduct() throws ItemNotFoundException {
    Product product = this.createProduct();
    products.add(product);

    List<Product> actualProducts = productRepository.findBySeller(product.getSellerId());

    Assertions.assertEquals(1, actualProducts.size());
    Assertions.assertTrue(actualProducts.contains(product));
  }

  @Test
  void findBySeller_whenProductIsNotInDB_thenReturnEmptyList()
    throws ItemNotFoundException {
    List<Product> actualProducts = productRepository.findBySeller(UUID.randomUUID());

    Assertions.assertTrue(actualProducts.isEmpty());
  }

  @Test
  void findWithTitleFilter_whenTitleMatches_thenReturnProduct() {
    Product product = this.createProduct();
    products.add(product);

    Optional<UUID> sellerId = Optional.empty();
    Optional<String> title = Optional.of(product.getTitle());
    Optional<ProductCategory> category = Optional.empty();
    Optional<Amount> minPrice = Optional.empty();
    Optional<Amount> maxPrice = Optional.empty();
    SearchProductFilterDto filter = new SearchProductFilterDto(
      sellerId,
      title,
      category,
      minPrice,
      maxPrice
    );

    List<Product> actualProducts = productRepository.findWithFilters(filter);

    Assertions.assertEquals(1, actualProducts.size());
    Assertions.assertTrue(actualProducts.contains(product));
  }

  @Test
  void findWithTitleFilter_whenTitleDontMatches_thenReturnEmptyLIst() {
    Product product = this.createProduct();
    products.add(product);

    Optional<UUID> sellerId = Optional.empty();
    Optional<String> title = Optional.of("Not a matching title");
    Optional<ProductCategory> category = Optional.empty();
    Optional<Amount> minPrice = Optional.empty();
    Optional<Amount> maxPrice = Optional.empty();
    SearchProductFilterDto filter = new SearchProductFilterDto(
      sellerId,
      title,
      category,
      minPrice,
      maxPrice
    );

    List<Product> actualProducts = productRepository.findWithFilters(filter);

    Assertions.assertTrue(actualProducts.isEmpty());
  }

  @Test
  void findWithFilters_whenSellerIdMatches_thenReturnProduct() {
    Product product = this.createProduct();
    products.add(product);

    Optional<UUID> sellerId = Optional.of(product.getSellerId());
    Optional<String> title = Optional.empty();
    Optional<ProductCategory> category = Optional.empty();
    Optional<Amount> minPrice = Optional.empty();
    Optional<Amount> maxPrice = Optional.empty();
    SearchProductFilterDto filter = new SearchProductFilterDto(
      sellerId,
      title,
      category,
      minPrice,
      maxPrice
    );

    List<Product> actualProducts = productRepository.findWithFilters(filter);

    Assertions.assertEquals(1, actualProducts.size());
    Assertions.assertTrue(actualProducts.contains(product));
  }

  @Test
  void findWithFilters_whenSellerIdDontMatches_thenReturnEmptyList() {
    Product product = this.createProduct();
    products.add(product);

    Optional<UUID> sellerId = Optional.of(UUID.randomUUID());
    Optional<String> title = Optional.empty();
    Optional<ProductCategory> category = Optional.of(ProductCategory.electronics);
    Optional<Amount> minPrice = Optional.empty();
    Optional<Amount> maxPrice = Optional.empty();
    SearchProductFilterDto filter = new SearchProductFilterDto(
      sellerId,
      title,
      category,
      minPrice,
      maxPrice
    );

    List<Product> actualProducts = productRepository.findWithFilters(filter);

    Assertions.assertTrue(actualProducts.isEmpty());
  }

  @Test
  void findWithFilters_whenCategoryMatches_thenReturnProduct() {
    Product product = this.createProduct();
    products.add(product);

    Optional<UUID> sellerId = Optional.empty();
    Optional<String> title = Optional.empty();
    Optional<ProductCategory> category = Optional.of(product.getCategory());
    Optional<Amount> minPrice = Optional.empty();
    Optional<Amount> maxPrice = Optional.empty();
    SearchProductFilterDto filter = new SearchProductFilterDto(
      sellerId,
      title,
      category,
      minPrice,
      maxPrice
    );

    List<Product> actualProducts = productRepository.findWithFilters(filter);

    Assertions.assertEquals(1, actualProducts.size());
    Assertions.assertTrue(actualProducts.contains(product));
  }

  @Test
  void findWithFilters_whenCategoryDontMatches_thenReturnEmptyList() {
    Product product = this.createProduct();
    products.add(product);

    Optional<UUID> sellerId = Optional.empty();
    Optional<String> title = Optional.empty();
    Optional<ProductCategory> category = Optional.of(ProductCategory.other);
    Optional<Amount> minPrice = Optional.empty();
    Optional<Amount> maxPrice = Optional.empty();
    SearchProductFilterDto filter = new SearchProductFilterDto(
      sellerId,
      title,
      category,
      minPrice,
      maxPrice
    );

    List<Product> actualProducts = productRepository.findWithFilters(filter);

    Assertions.assertTrue(actualProducts.isEmpty());
  }

  @Test
  void findWithFilters_whenMinPriceMatches_thenReturnProduct() {
    Product product = this.createProduct();
    products.add(product);

    Optional<UUID> sellerId = Optional.empty();
    Optional<String> title = Optional.empty();
    Optional<ProductCategory> category = Optional.empty();
    Optional<Amount> minPrice = Optional.of(product.getSuggestedPrice());
    Optional<Amount> maxPrice = Optional.empty();
    SearchProductFilterDto filter = new SearchProductFilterDto(
      sellerId,
      title,
      category,
      minPrice,
      maxPrice
    );

    List<Product> actualProducts = productRepository.findWithFilters(filter);

    Assertions.assertEquals(1, actualProducts.size());
    Assertions.assertTrue(actualProducts.contains(product));
  }

  @Test
  void findWithFilters_whenMinPriceDontMatches_thenReturnEmptyList() {
    Product product = this.createProduct();
    products.add(product);

    Amount minPriceFilter = new Amount(product.getSuggestedPrice().getValue() + 1);

    Optional<UUID> sellerId = Optional.empty();
    Optional<String> title = Optional.empty();
    Optional<ProductCategory> category = Optional.empty();
    Optional<Amount> minPrice = Optional.of(minPriceFilter);
    Optional<Amount> maxPrice = Optional.empty();
    SearchProductFilterDto filter = new SearchProductFilterDto(
      sellerId,
      title,
      category,
      minPrice,
      maxPrice
    );

    List<Product> actualProducts = productRepository.findWithFilters(filter);

    Assertions.assertTrue(actualProducts.isEmpty());
  }

  @Test
  void findWithFilters_whenMaxPriceMatches_thenReturnProduct() {
    Product product = this.createProduct();
    products.add(product);

    Optional<UUID> sellerId = Optional.empty();
    Optional<String> title = Optional.empty();
    Optional<ProductCategory> category = Optional.empty();
    Optional<Amount> minPrice = Optional.empty();
    Optional<Amount> maxPrice = Optional.of(product.getSuggestedPrice());
    SearchProductFilterDto filter = new SearchProductFilterDto(
      sellerId,
      title,
      category,
      minPrice,
      maxPrice
    );

    List<Product> actualProducts = productRepository.findWithFilters(filter);

    Assertions.assertEquals(1, actualProducts.size());
    Assertions.assertTrue(actualProducts.contains(product));
  }

  @Test
  void findWithFilters_whenMaxPriceDontMatches_thenReturnEmptyList() {
    Product product = this.createProduct();
    products.add(product);

    Amount maxPriceFilter = new Amount(product.getSuggestedPrice().getValue() - 1);

    Optional<UUID> sellerId = Optional.empty();
    Optional<String> title = Optional.empty();
    Optional<ProductCategory> category = Optional.empty();
    Optional<Amount> minPrice = Optional.empty();
    Optional<Amount> maxPrice = Optional.of(maxPriceFilter);
    SearchProductFilterDto filter = new SearchProductFilterDto(
      sellerId,
      title,
      category,
      minPrice,
      maxPrice
    );

    List<Product> actualProducts = productRepository.findWithFilters(filter);

    Assertions.assertTrue(actualProducts.isEmpty());
  }

  @Test
  void findWithFilters_whenNoFilters_thenReturnAllProducts() {
    Product product = this.createProduct();
    products.add(product);

    Optional<UUID> sellerId = Optional.empty();
    Optional<String> title = Optional.empty();
    Optional<ProductCategory> category = Optional.empty();
    Optional<Amount> minPrice = Optional.empty();
    Optional<Amount> maxPrice = Optional.empty();
    SearchProductFilterDto filter = new SearchProductFilterDto(
      sellerId,
      title,
      category,
      minPrice,
      maxPrice
    );

    List<Product> actualProducts = productRepository.findWithFilters(filter);

    Assertions.assertEquals(products.size(), actualProducts.size());
  }
}
