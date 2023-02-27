package ulaval.glo2003.product.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.NotPermittedException;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.offer.domain.Offer;
import ulaval.glo2003.offer.domain.OfferRepository;
import ulaval.glo2003.offer.service.OfferService;
import ulaval.glo2003.product.api.ProductOffersResponseDto;
import ulaval.glo2003.product.domain.*;
import ulaval.glo2003.seller.domain.Seller;
import ulaval.glo2003.seller.domain.SellerRepository;

public class ProductService {

  private final ProductRepository productRepository;
  private final SellerRepository sellerRepository;
  private final ProductFactory productFactory;
  private final ProductDtoMapper productDtoMapper;
  private final OfferService offerService;

  public ProductService(
    ProductRepository productRepository,
    SellerRepository sellerRepository,
    ProductFactory productFactory,
    ProductDtoMapper productDtoMapper,
    OfferService offerService
  ) {
    this.productFactory = productFactory;
    this.sellerRepository = sellerRepository;
    this.productRepository = productRepository;
    this.productDtoMapper = productDtoMapper;
    this.offerService = offerService;
  }

  public UUID saveProduct(ProductDto productDto) throws ItemNotFoundException {
    sellerRepository.findById(productDto.getSellerId());
    Product product = productFactory.createProduct(productDto);

    productRepository.save(product);
    return product.getId();
  }

  public List<Product> fetchSellerProduct(UUID sellerId) {
    return productRepository.findBySeller(sellerId);
  }

  public GetProductResponseDto fetchProduct(UUID productId) throws ItemNotFoundException {
    Product foundProduct = productRepository.findById(productId);
    Seller foundSeller = sellerRepository.findById(foundProduct.getSellerId());
    List<Offer> foundOffers = offerService.getProductOffers(productId);

    ProductSellerDto productSellerDto = productDtoMapper.productSellerToDto(foundSeller);
    ProductOffersResponseDto productOffersResponseDto = productDtoMapper.productOffersToDto(
      foundOffers.size(),
      getOffersAvgAmount(foundOffers)
    );

    return productDtoMapper.toProductResponseDto(
      foundProduct,
      productSellerDto,
      productOffersResponseDto
    );
  }

  public Optional<Amount> getOffersAvgAmount(List<Offer> offers) {
    Amount offerAvgAmount = null;

    if (!offers.isEmpty()) {
      double totalOffersAmount = offers
        .stream()
        .map(offer -> offer.getAmount().getValue())
        .reduce(Double::sum)
        .orElse(0.0);

      double averageOffersAmount = totalOffersAmount / (double) offers.size();
      offerAvgAmount = new Amount(averageOffersAmount);
    }

    return Optional.ofNullable(offerAvgAmount);
  }

  public Optional<Amount> getOffersMinAmount(List<Offer> offers) {
    Amount offerMinAmount = null;

    if (!offers.isEmpty()) {
      double minAmount = offers
        .stream()
        .map(offer -> offer.getAmount().getValue())
        .reduce(Double::min)
        .orElse(0.0);
      offerMinAmount = new Amount(minAmount);
    }

    return Optional.ofNullable(offerMinAmount);
  }

  public Optional<Amount> getOffersMaxAmount(List<Offer> offers) {
    Amount offerMaxAmount = null;

    if (!offers.isEmpty()) {
      double maxAmount = offers
        .stream()
        .map(offer -> offer.getAmount().getValue())
        .reduce(Double::max)
        .orElse(0.0);
      offerMaxAmount = new Amount(maxAmount);
    }

    return Optional.ofNullable(offerMaxAmount);
  }

  public List<GetProductResponseDto> fetchAllProducts() throws ItemNotFoundException {
    List<Product> products = productRepository.fetchAll();
    List<GetProductResponseDto> productResponseDtos = new ArrayList<>();

    for (Product product : products) {
      Seller foundSeller = sellerRepository.findById(product.getSellerId());
      List<Offer> foundOffers = offerService.getProductOffers(product.getId());

      ProductSellerDto productSellerDto = productDtoMapper.productSellerToDto(
        foundSeller
      );
      ProductOffersResponseDto productOffersResponseDto = productDtoMapper.productOffersToDto(
        foundOffers.size(),
        getOffersAvgAmount(foundOffers)
      );
      productResponseDtos.add(
        productDtoMapper.toProductResponseDto(
          product,
          productSellerDto,
          productOffersResponseDto
        )
      );
    }

    return productResponseDtos;
  }

  public void addOfferToProduct(CreateOfferDto createOfferDto)
    throws ItemNotFoundException, NotPermittedException, InvalidParameterException {
    Product product = productRepository.findById(createOfferDto.productId);
    List<Offer> offers = offerService.getProductOffers(createOfferDto.productId);

    if (
      offers
        .stream()
        .anyMatch(offer ->
          offer.getProductId().equals(createOfferDto.productId) &&
          offer.getBuyerUserName().equals(createOfferDto.buyerUserName)
        )
    ) {
      throw new NotPermittedException(
        String.format(
          "User %s already made an offer for this product",
          createOfferDto.buyerUserName
        )
      );
    }

    if (product.getSuggestedPrice().getValue() > createOfferDto.amount.getValue()) {
      throw new InvalidParameterException(
        String.format("The amount must be above %f$", createOfferDto.amount.getValue())
      );
    }

    if (createOfferDto.message.length() < 100) {
      throw new InvalidParameterException(
        "Message length must be at least 100 characters long"
      );
    }

    offerService.createOffer(createOfferDto);
  }
}
