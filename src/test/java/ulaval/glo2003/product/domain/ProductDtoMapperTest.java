package ulaval.glo2003.product.domain;

import static com.google.common.truth.Truth.assertThat;
import static com.google.common.truth.Truth8.assertThat;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.product.api.ProductOffersResponseDto;

class ProductDtoMapperTest {

  private ProductDtoMapper productDtoMapper;

  private final UUID uuid = UUID.randomUUID();
  private final UUID sellerId = UUID.randomUUID();
  private final String title = "Nice hairbrush";
  private final String description = "Pink and all.";
  private final Amount suggestedPrice = new Amount(34.21);
  private final ProductCategory category = ProductCategory.BEAUTY;
  private final SaleStatus saleStatus = SaleStatus.ONGOING;
  private final LocalDateTime createdAt = LocalDateTime.now();
  private final String sellerName = "SellerName";
  private final int count = 1;
  private Amount avgAmount = new Amount(33.33);
  private Optional<Amount> optAvgAmount = Optional.of(avgAmount);

  @BeforeEach
  void SetUp() {
    productDtoMapper = new ProductDtoMapper();
  }

  @Test
  void toProductResponseDTOReturnAGetProductResponseDTO() {
    Product product = new Product(
      uuid,
      title,
      description,
      suggestedPrice,
      category,
      createdAt,
      saleStatus,
      sellerId,
      new ArrayList<>()
    );
    ProductSellerDto productSellerDTO = new ProductSellerDto(
      sellerId.toString(),
      sellerName
    );
    ProductOffersResponseDto productOffersResponseDto = new ProductOffersResponseDto(
      count,
      optAvgAmount
    );

    GetProductResponseDto getProductResponseDto = productDtoMapper.toProductResponseDto(
      product,
      productSellerDTO,
      productOffersResponseDto
    );

    assertThat(getProductResponseDto.id).isEqualTo(uuid.toString());
    assertThat(getProductResponseDto.createdAt).isEqualTo(createdAt);
    assertThat(getProductResponseDto.title).isEqualTo(title);
    assertThat(getProductResponseDto.description).isEqualTo(description);
    assertThat(getProductResponseDto.suggestedPrice).isEqualTo(suggestedPrice.getValue());
    assertThat(getProductResponseDto.category).isEqualTo(category);
    assertThat(getProductResponseDto.saleStatus).isEqualTo(saleStatus);
    assertThat(getProductResponseDto.seller.id).isEqualTo(sellerId.toString());
    assertThat(getProductResponseDto.seller.name).isEqualTo(sellerName);
    assertThat(getProductResponseDto.offers.count).isEqualTo(count);
    assertThat(getProductResponseDto.offers.avgAmount).hasValue(avgAmount.getValue());
  }
}
