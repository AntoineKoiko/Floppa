package ulaval.glo2003.seller.domain;

import ulaval.glo2003.product.domain.Product;
import ulaval.glo2003.product.domain.ProductDto;

import java.util.List;
import java.util.stream.Collectors;

public class SellerDtoMapper {
    public FetchSellerDto toDto(Seller seller, List<ProductDto> products) {
        return new FetchSellerDto(
                seller.getId(),
                seller.getName(),
                seller.getBirthdate(),
                seller.getEmail(),
                seller.getPhoneNumber(),
                seller.getBio(),
                seller.getCreatedAt(),
                products
        );
    }
}
