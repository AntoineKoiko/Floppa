package ulaval.glo2003.product.infra;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import ulaval.glo2003.product.domain.Product;
import ulaval.glo2003.product.domain.Product;
import ulaval.glo2003.product.domain.ProductDto;
import ulaval.glo2003.product.domain.ProductDtoMapper;
import ulaval.glo2003.product.domain.ProductRepository;
import ulaval.glo2003.product.domain.ProductRepository;

public class ProductRepositoryInMemoryImpl implements ProductRepository {

    private final List<Product> products;
    private final ProductDtoMapper productDtoMapper;

    public ProductRepositoryInMemoryImpl(List<Product> products) {
        this.products = products;
        this.productDtoMapper = new ProductDtoMapper();
    }

    @Override
    public void save(Product product) {
        products.add(product);
    }

    @Override
    public List<Product> fetchAll() {
        return products;
    }

    @Override
    public Product findById(UUID id) {
        return products
                .stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Unknown product"));
    }

    @Override
    public List<ProductDto> findBySeller(UUID sellerId) {
        List<Product> sellerProducts = products
                .stream()
                .filter(product -> product.getSellerId().equals(sellerId))
                .collect(Collectors.toList());
        if (sellerProducts.isEmpty()) {
            sellerProducts = Collections.emptyList();
        }

        return productDtoMapper.toDtos(sellerProducts);
    }
}
