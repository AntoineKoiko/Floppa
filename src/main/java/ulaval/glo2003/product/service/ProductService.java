package ulaval.glo2003.product.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.NotPermittedException;
import ulaval.glo2003.offer.domain.Offer;
import ulaval.glo2003.offer.service.OfferService;
import ulaval.glo2003.product.api.ProductOffersResponseDto;
import ulaval.glo2003.product.domain.*;
import ulaval.glo2003.seller.domain.Seller;
import ulaval.glo2003.seller.domain.SellerRepository;

public class ProductService {

  private static final int OFFER_MIN_MSG_LENGTH = 100;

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
    sellerRepository.findById(productDto.sellerId);
    Product product = productFactory.createProduct(productDto);

    productRepository.save(product);
    return product.getId();
  }

  public List<Product> fetchSellerProduct(UUID sellerId) throws ItemNotFoundException {
    return productRepository.findBySeller(sellerId);
  }

  public GetProductResponseDto fetchProduct(UUID productId) throws ItemNotFoundException {
    Product foundProduct = productRepository.findById(productId);
    Seller foundSeller = sellerRepository.findById(foundProduct.getSellerId());
    List<Offer> foundOffers = offerService.getProductOffers(productId);

    foundProduct.setOffers(foundOffers);

    ProductSellerDto productSellerDto = productDtoMapper.productSellerToDto(foundSeller);
    ProductOffersResponseDto productOffersResponseDto = productDtoMapper.productOffersToDto(
      foundProduct.getNumberOfOffers(),
      foundProduct.getOffersAvgAmount()
    );

    return productDtoMapper.toProductResponseDto(
      foundProduct,
      productSellerDto,
      productOffersResponseDto
    );
  }

  public List<GetProductResponseDto> fetchAllProducts(SearchProductFilterDto filter)
    throws ItemNotFoundException {
    List<Product> products = productRepository.findWithFilters(filter);
    List<GetProductResponseDto> productResponseDtos = new ArrayList<>();

    for (Product product : products) {
      Seller foundSeller = sellerRepository.findById(product.getSellerId());
      List<Offer> foundOffers = offerService.getProductOffers(product.getId());

      product.setOffers(foundOffers);

      ProductSellerDto productSellerDto = productDtoMapper.productSellerToDto(
        foundSeller
      );
      ProductOffersResponseDto productOffersResponseDto = productDtoMapper.productOffersToDto(
        product.getNumberOfOffers(),
        product.getOffersAvgAmount()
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
    product.setOffers(offers);

    if (product.isSold()) {
      throw new NotPermittedException(
        String.format("Impossible to make an offer on a sold product")
      );
    }

    if (product.hasOfferWithUsername(createOfferDto.buyerUserName)) {
      throw new NotPermittedException(
        String.format(
          "User %s already made an offer for this product",
          createOfferDto.buyerUserName
        )
      );
    }

    if (!product.isPriceAcceptable(createOfferDto.amount)) {
      throw new InvalidParameterException(
        String.format(
          "The amount must be equal to or above %.2f$",
          product.getSuggestedPrice().getValue()
        )
      );
    }

    if (createOfferDto.message.length() < OFFER_MIN_MSG_LENGTH) {
      throw new InvalidParameterException(
        String.format(
          "Message length must be at least %d characters long",
          OFFER_MIN_MSG_LENGTH
        )
      );
    }

    offerService.createOffer(createOfferDto);
  }

  public void sellProduct(SellProductDto sellProductDto)
    throws ItemNotFoundException, NotPermittedException {
    sellerRepository.findById(sellProductDto.sellerId);
    Product productToSell = productRepository.findById(sellProductDto.productId);

    if (productToSell.isSold()) {
      throw new NotPermittedException("Item has already been sold");
    }

    Offer offer = offerService.getOfferByUsername(
      sellProductDto.username,
      productToSell.getId()
    );
    offer.setStatusToSelected();
    productToSell.setSaleStatusToSold();
  }
}
