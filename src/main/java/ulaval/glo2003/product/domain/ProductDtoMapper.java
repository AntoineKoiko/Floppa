package ulaval.glo2003.product.domain;

import java.util.Optional;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.product.api.ProductOffersResponseDto;
import ulaval.glo2003.seller.domain.Seller;

public class ProductDtoMapper {

  public ProductSellerDto toProductSellerToDto(Seller seller) {
    return new ProductSellerDto(seller.getId().toString(), seller.getName());
  }

  public ProductOffersResponseDto toProductOffersToDto(
    Integer offersCount,
    Optional<Amount> avgAmount
  ) {
    return new ProductOffersResponseDto(offersCount, avgAmount);
  }

  public GetProductResponseDto toProductResponseDto(Product product, Seller seller) {
    ProductSellerDto productSellerDto = this.toProductSellerToDto(seller);
    ProductOffersResponseDto productOffersResponseDto =
      this.toProductOffersToDto(
          product.getNumberOfOffers(),
          product.getOffersAvgAmount()
        );
    return new GetProductResponseDto(
      product.getId().toString(),
      product.getCreatedAt(),
      product.getTitle(),
      product.getDescription(),
      product.getSuggestedPrice().getValue(),
      product.getCategory(),
      product.getSaleStatus(),
      productSellerDto,
      productOffersResponseDto
    );
  }
}
