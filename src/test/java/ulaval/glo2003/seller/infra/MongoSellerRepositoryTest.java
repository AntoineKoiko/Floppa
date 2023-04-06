package ulaval.glo2003.seller.infra;

import ulaval.glo2003.seller.domain.SellerRepository;

class MongoSellerRepositoryTest extends SellerRepositoryITest {

  @Override
  protected SellerRepository createRepository() {
    return new MongoSellerRepository("floppa-test");
  }
}
