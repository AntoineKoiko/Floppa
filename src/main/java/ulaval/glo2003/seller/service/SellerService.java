package ulaval.glo2003.seller.service;

import java.util.List;
import java.util.UUID;

import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.product.domain.ProductDto;
import ulaval.glo2003.product.service.ProductService;
import ulaval.glo2003.seller.domain.*;

public class SellerService {

    private final SellerRepository sellerRepository;
    private final SellerFactory sellerFactory;
    private final ProductService productService;
    private final SellerDtoMapper sellerDtoMapper;

    public SellerService(
            SellerRepository sellerRepository,
            SellerFactory sellerFactory,
            ProductService productService,
            SellerDtoMapper sellerDtoMapper
    ) {
        this.sellerRepository = sellerRepository;
        this.sellerFactory = sellerFactory;
        this.productService = productService;
        this.sellerDtoMapper = sellerDtoMapper;
    }

    public UUID registerSeller(RegisterSellerDto registerSellerDto) {
        Seller seller = sellerFactory.createSeller(registerSellerDto);
        sellerRepository.save(seller);
        return seller.getId();
    }

    public List<Seller> fetchAllSellers() {
        return sellerRepository.fetchAll();
    }

    public FetchSellerDto fetchSeller(UUID sellerId) throws ItemNotFoundException {
        Seller seller = sellerRepository.findById(sellerId);
        List<ProductDto> sellersProducts = productService.fetchSellerProduct(sellerId);

        return sellerDtoMapper.toDto(seller, sellersProducts);
    }
}
