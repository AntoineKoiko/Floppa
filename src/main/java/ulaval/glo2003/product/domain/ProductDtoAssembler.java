package ulaval.glo2003.product.domain;

import java.util.Optional;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.product.api.response.ProductOffersResponseDto;
import ulaval.glo2003.product.domain.dto.GetProductResponseDto;
import ulaval.glo2003.product.domain.dto.ProductSellerDto;
import ulaval.glo2003.seller.domain.Seller;

public class ProductDtoAssembler {

  public ProductSellerDto productSellerToDto(Seller seller) {
    return new ProductSellerDto(seller.getId().toString(), seller.getName());
  }

  public ProductOffersResponseDto productOffersToDto(
    Integer offersCount,
    Optional<Amount> avgAmount
  ) {
    return new ProductOffersResponseDto(offersCount, avgAmount);
  }

  public GetProductResponseDto toProductResponseDto(
    Product product,
    ProductSellerDto productSellerDto,
    ProductOffersResponseDto productOffersResponseDto
  ) {
    return new GetProductResponseDto(
      product.getId().toString(),
      product.getCreatedAt(),
      product.getTitle(),
      product.getDescription(),
      product.getSuggestedPrice().getValue(),
      product.getCategory(),
      productSellerDto,
      productOffersResponseDto
    );
  }
}
