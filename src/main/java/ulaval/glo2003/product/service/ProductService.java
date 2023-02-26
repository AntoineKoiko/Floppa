package ulaval.glo2003.product.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.offer.domain.Offer;
import ulaval.glo2003.offer.domain.OfferRepository;
import ulaval.glo2003.product.api.ProductOffersResponseDto;
import ulaval.glo2003.product.domain.*;
import ulaval.glo2003.seller.domain.Seller;
import ulaval.glo2003.seller.domain.SellerRepository;

public class ProductService {

  private final ProductRepository productRepository;
  private final SellerRepository sellerRepository;
  private final ProductFactory productFactory;
  private final OfferRepository offerRepository;

  public ProductService(
    ProductRepository productRepository,
    SellerRepository sellerRepository,
    ProductFactory productFactory,
    OfferRepository offerRepository
  ) {
    this.productFactory = productFactory;
    this.sellerRepository = sellerRepository;
    this.productRepository = productRepository;
    this.offerRepository = offerRepository;
  }

  public UUID saveProduct(ProductDto productDto) throws ItemNotFoundException {
    sellerRepository.findById(productDto.getSellerId());
    Product product = productFactory.createProduct(productDto);

    productRepository.save(product);
    return product.getId();
  }

  public List<ProductDto> fetchSellerProduct(UUID sellerId) {
    return productRepository.findBySeller(sellerId);
  }

  public GetProductResponseDto fetchProduct(UUID productId) throws ItemNotFoundException {
    Product foundProduct = productRepository.findById(productId);
    Seller foundSeller = sellerRepository.findById(foundProduct.getSellerId());
    List<Offer> foundOffers = offerRepository.findOffersByProductId(productId);

    ProductSellerDto productSellerDto = new ProductSellerDto(
      foundSeller.getId().toString(),
      foundSeller.getName()
    );

    ProductOffersResponseDto productOffersResponseDto = new ProductOffersResponseDto(
      foundOffers.size(),
      getOffersAvgAmount(foundOffers)
    );

    return new GetProductResponseDto(
      foundProduct.getId().toString(),
      foundProduct.getCreatedAt(),
      foundProduct.getTitle(),
      foundProduct.getDescription(),
      foundProduct.getSuggestedPrice(),
      foundProduct.getCategory(),
      productSellerDto,
      productOffersResponseDto
    );
  }

  private Optional<Amount> getOffersAvgAmount(List<Offer> offers) {
    double totalOffersAmount = offers
      .stream()
      .map(offer -> offer.getAmount().getValue())
      .reduce(Double::sum)
      .orElse(0.0);
    double averageOffersAmount = totalOffersAmount > 0
      ? totalOffersAmount / (double) offers.size()
      : 0;
    Amount amount = averageOffersAmount > 0 ? new Amount(averageOffersAmount) : null;

    return Optional.ofNullable(amount);
  }
}
