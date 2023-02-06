package ulaval.glo2003.product.service;

import java.util.List;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.product.domain.Product;
import ulaval.glo2003.product.domain.ProductDto;
import ulaval.glo2003.product.domain.ProductFactory;
import ulaval.glo2003.product.domain.ProductRepository;
import ulaval.glo2003.seller.domain.Seller;
import ulaval.glo2003.seller.domain.SellerRepository;

public class ProductService {

    private final ProductRepository productRepository;
    private final SellerRepository sellerRepository;
    private final ProductFactory productFactory;

    public ProductService(
            ProductRepository productRepository,
            SellerRepository sellerRepository,
            ProductFactory productFactory
    ) {
        this.productFactory = productFactory;
        this.sellerRepository = sellerRepository;
        this.productRepository = productRepository;
    }

    public UUID saveProduct(ProductDto productDto)
            throws ItemNotFoundException {
        Product product = productFactory.createProduct(productDto);

        Seller seller = sellerRepository.findById(productDto.getSellerId());
        if (seller == null) {
            throw new ItemNotFoundException("Unknown seller");
        }

        productRepository.save(product);
        return product.getId();
    }

    public List<ProductDto> fetchSellerProduct(UUID sellerId) {
        return productRepository.findBySeller(sellerId);
    }
}
