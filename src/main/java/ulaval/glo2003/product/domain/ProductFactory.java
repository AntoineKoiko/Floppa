package ulaval.glo2003.product.domain;

import ulaval.glo2003.app.domain.Amount;

import java.util.Date;
import java.util.UUID;

public class ProductFactory {
    public Product createProduct(
            String title,
            String description,
            Amount suggestedPrice,
            ProductCategory category,
            UUID sellerId
    ) {
        UUID id = UUID.randomUUID();
        Date creationDate = new Date();
        return new Product(
                id,
                title,
                description,
                suggestedPrice,
                category,
                creationDate,
                sellerId);
    }

    public Product createProduct(ProductDto productDto) {
        return createProduct(
                productDto.getTitle(),
                productDto.getDescription(),
                productDto.getSuggestedPrice(),
                productDto.getCategory(),
                productDto.getSellerId()
        );
    }
}
