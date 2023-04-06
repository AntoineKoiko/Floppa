package ulaval.glo2003.product.infra;

import ulaval.glo2003.product.domain.ProductRepository;

class MongoProductRepositoryTest extends ProductRepositoryITest {

  @Override
  protected ProductRepository createRepository() {
    return new MongoProductRepository("floppa-test");
  }
}
