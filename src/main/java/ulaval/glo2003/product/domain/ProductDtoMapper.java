package ulaval.glo2003.product.domain;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.product.api.ProductOffersResponseDto;
import ulaval.glo2003.seller.domain.Seller;

public class ProductDtoMapper {

  public List<ProductDto> toProductsDtos(List<Product> products) {
    return products.stream().map(p -> toProductDto(p)).collect(Collectors.toList());
  }

  public ProductDto toProductDto(Product product) {
    return new ProductDto(
      product.getTitle(),
      product.getDescription(),
      product.getSuggestedPrice(),
      product.getCategory(),
      product.getSellerId()
    );
  }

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
