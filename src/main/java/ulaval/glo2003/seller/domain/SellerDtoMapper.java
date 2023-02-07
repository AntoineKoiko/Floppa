package ulaval.glo2003.seller.domain;

import java.util.List;
import java.util.stream.Collectors;

import ulaval.glo2003.product.domain.Product;
import ulaval.glo2003.product.domain.ProductDto;

public class SellerDtoMapper {

    public FetchSellerDto toDto(Seller seller, List<ProductDto> products) {
        return new FetchSellerDto(
                seller.getId(),
                seller.getName(),
                seller.getBirthdate(),
                seller.getEmail().getEmail(),
                seller.getPhoneNumber().getNumber(),
                seller.getBio(),
                seller.getCreatedAt(),
                products
        );
    }
}
