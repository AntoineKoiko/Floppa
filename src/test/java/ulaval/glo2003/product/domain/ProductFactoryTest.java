package ulaval.glo2003.product.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.product.domain.dto.ProductDto;

class ProductFactoryTest {

  private ProductFactory productFactory;

  @BeforeEach
  public void setUpProductFactory() {
    productFactory = new ProductFactory();
  }

  @Test
  public void createProduct_shouldCreateProduct() {
    //given

    //when
    Product product = productFactory.createProduct(
      "title",
      "description",
      new Amount(10),
      ProductCategory.HOUSING,
      UUID.randomUUID()
    );

    //then
    assertNotNull(product);
  }

  @Test
  public void createProduct_shouldCreatedDateCorrespondToRuntimeExecution() {
    //given
    LocalDateTime before = LocalDateTime.now().minusDays(1);

    //when
    Product product = productFactory.createProduct(
      "title",
      "description",
      new Amount(10),
      ProductCategory.HOUSING,
      UUID.randomUUID()
    );
    LocalDateTime after = LocalDateTime.now().plusDays(1);

    //then
    assertTrue(
      product
        .getCreatedAt()
        .after(Date.from(before.atZone(java.time.ZoneId.systemDefault()).toInstant()))
    );
    assertTrue(
      product
        .getCreatedAt()
        .before(Date.from(after.atZone(java.time.ZoneId.systemDefault()).toInstant()))
    );
  }

  @Test
  public void givenProductDto_whenCreateProduct_thenIsEqualtoDto() {
    //given
    UUID sellerId = UUID.randomUUID();
    ProductDto productDto = new ProductDto(
      "title",
      "description",
      new Amount(10),
      ProductCategory.HOUSING,
      sellerId
    );

    //when
    Product product = productFactory.createProduct(productDto);

    //then
    assertEquals(productDto.getTitle(), product.getTitle());
    assertEquals(productDto.getDescription(), product.getDescription());
    assertEquals(productDto.getSuggestedPrice(), product.getSuggestedPrice());
    assertEquals(productDto.getCategory(), product.getCategory());
    assertEquals(productDto.getSellerId(), product.getSellerId());
  }
}
