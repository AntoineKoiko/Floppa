package ulaval.glo2003.product.domain;

import java.util.List;
import java.util.stream.Collectors;

public class ProductDtoMapper {
    public List<ProductDto> toDtos(List<Product> products) {
        return products.stream().map(p -> toDto(p)).collect(Collectors.toList());
    }
    public ProductDto toDto(Product product) {
        return new ProductDto(
                product.getId(),
                product.getCreatedAt(),
                product.getTitle(),
                product.getDescription(),
                product.getSuggestedPrice(),
                product.getCategory()
        );
    }
}
