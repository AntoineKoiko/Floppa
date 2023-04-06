package ulaval.glo2003.seller.infra;

import org.junit.jupiter.api.AfterAll;
import ulaval.glo2003.seller.domain.SellerRepository;

class MongoSellerRepositoryTest extends SellerRepositoryITest {

  private static SellerRepository sellerRepository;

  @Override
  protected SellerRepository createRepository() {
    sellerRepository = new MongoSellerRepository("floppa-test");
    return sellerRepository;
  }

  @AfterAll
  protected static void cleanDB() {
    sellerRepository.deleteAll();
  }
}
