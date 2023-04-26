package ulaval.glo2003.product.infra;

import static com.google.common.truth.Truth.assertThat;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.product.domain.*;

public abstract class ProductRepositoryITest {

  private String BUYER_USERNAME = "Joe";
  protected ProductRepository productRepository;

  protected abstract ProductRepository createRepository();

  @BeforeEach
  public void setUp() {
    productRepository = createRepository();
  }

  private Product createProduct() {
    UUID id = UUID.randomUUID();
    String title = "title";
    String description = "description";
    Amount price = new Amount(10);
    UUID sellerId = UUID.randomUUID();
    ProductCategory category = ProductCategory.housing;
    SaleStatus saleStatus = SaleStatus.ongoing;
    List<Offer> offers = new ArrayList<>();
    offers.add(
      new Offer(
        "Message",
        new Amount(11),
        id,
        BUYER_USERNAME,
        SelectedStatus.notselected,
        LocalDateTime.now().minusDays(1)
      )
    );
    return new Product(
      id,
      title,
      description,
      price,
      category,
      LocalDateTime.now(),
      saleStatus,
      sellerId,
      offers
    );
  }

  @Test
  void givenProduct_whenSaving_thenDBContainsProduct() throws ItemNotFoundException {
    Product newProduct = createProduct();

    productRepository.save(newProduct);
    Product savedProduct = productRepository.findById(newProduct.getId());

    assertThat(savedProduct.getId()).isEqualTo(newProduct.getId());
  }

  @Test
  void findById_whenProductIsNotInDB_thenThrowItemNotFoundException() {
    Executable fetchProduct = () -> productRepository.findById(UUID.randomUUID());

    assertThrows(ItemNotFoundException.class, fetchProduct);
  }

  @Test
  void findBySeller_whenProductIsInDB_thenReturnsProduct() throws ItemNotFoundException {
    Product product = createProduct();
    productRepository.save(product);

    List<Product> sellersProducts = productRepository.findBySeller(product.getSellerId());

    assertTrue(sellersProducts.contains(product));
  }

  @Test
  void findBySeller_whenProductIsNotInDB_thenReturnsEmptyList()
    throws ItemNotFoundException {
    List<Product> sellersProducts = productRepository.findBySeller(UUID.randomUUID());

    assertTrue(sellersProducts.isEmpty());
  }

  @Test
  void findWithTitleFilter_whenTitleMatches_thenReturnProduct() {
    Product product = createProduct();
    productRepository.save(product);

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

    List<Product> foundProducts = productRepository.findWithFilters(filter);

    assertTrue(foundProducts.contains(product));
  }

  @Test
  void findWithTitleFilter_whenTitleDoesNotMatches_thenReturnEmptyLIst() {
    Product product = createProduct();
    productRepository.save(product);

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

    assertFalse(actualProducts.contains(product));
  }

  @Test
  void findWithFilters_whenSellerIdMatches_thenReturnProduct() {
    Product product = createProduct();
    productRepository.save(product);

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

    assertTrue(actualProducts.contains(product));
  }

  @Test
  void findWithFilters_whenSellerIdDoesNotMatches_thenReturnEmptyList() {
    Product product = createProduct();
    productRepository.save(product);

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

    assertFalse(actualProducts.contains(product));
  }

  @Test
  void findWithFilters_whenCategoryMatches_thenReturnProduct() {
    Product product = createProduct();
    productRepository.save(product);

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

    assertTrue(actualProducts.contains(product));
  }

  @Test
  void findWithFilters_whenCategoryDoesNotMatches_thenReturnEmptyList() {
    Product product = createProduct();
    productRepository.save(product);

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

    assertFalse(actualProducts.contains(product));
  }

  @Test
  void findWithFilters_whenMinPriceMatches_thenReturnProduct() {
    Product product = createProduct();
    productRepository.save(product);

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

    assertTrue(actualProducts.contains(product));
  }

  @Test
  void findWithFilters_whenMinPriceDoesNotMatches_thenReturnEmptyList() {
    Product product = createProduct();
    productRepository.save(product);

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

    assertFalse(actualProducts.contains(product));
  }

  @Test
  void findWithFilters_whenMaxPriceMatches_thenReturnProduct() {
    Product product = createProduct();
    productRepository.save(product);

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

    assertTrue(actualProducts.contains(product));
  }

  @Test
  void findWithFilters_whenMaxPriceDoesNotMatches_thenReturnEmptyList() {
    Product product = createProduct();
    productRepository.save(product);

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

    assertFalse(actualProducts.contains(product));
  }

  @Test
  void givenExistingBuyer_whenFindByBuyer_thenReturnsProducts()
    throws ItemNotFoundException {
    Product product = createProduct();

    productRepository.save(product);

    List<Product> actualProducts = productRepository.findByBuyer(BUYER_USERNAME);

    assertTrue(actualProducts.contains(product));
  }

  @Test
  void givenNonExistingBuyer_whenFindByBuyer_expectThrowsItemNotFoundException() {
    Product product = createProduct();

    productRepository.save(product);

    Executable fetchByBuyer = () -> productRepository.findByBuyer("SomeRandomName");

    assertThrows(ItemNotFoundException.class, fetchByBuyer);
  }
}
