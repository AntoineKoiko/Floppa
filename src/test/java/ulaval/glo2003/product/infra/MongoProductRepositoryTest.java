package ulaval.glo2003.product.infra;

import org.junit.jupiter.api.AfterAll;
import ulaval.glo2003.product.domain.ProductRepository;

class MongoProductRepositoryTest extends ProductRepositoryITest {

  private static ProductRepository productRepository;

  @Override
  protected ProductRepository createRepository() {
    productRepository = new MongoProductRepository("floppa-test");
    return productRepository;
  }

  @AfterAll
  protected static void cleanDB() {
    productRepository.deleteAll();
  }
}
