package ulaval.glo2003.seller.domain;

import java.util.List;
import ulaval.glo2003.product.domain.ProductDto;

public class SellerDtoMapper {

  public FetchSellerDto toDto(Seller seller, List<ProductDto> products) {
    return new FetchSellerDto(
      seller.getId(),
      seller.getName(),
      seller.getBirthdate(),
      seller.getEmail().toString(),
      seller.getPhoneNumber().toString(),
      seller.getBio(),
      seller.getCreatedAt(),
      products
    );
  }
}
