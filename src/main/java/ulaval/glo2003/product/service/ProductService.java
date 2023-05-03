package ulaval.glo2003.product.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.app.exceptions.NotPermittedException;
import ulaval.glo2003.common.FieldValidationUtil;
import ulaval.glo2003.product.domain.*;
import ulaval.glo2003.product.domain.Offer;
import ulaval.glo2003.product.domain.OfferFactory;
import ulaval.glo2003.seller.domain.Seller;
import ulaval.glo2003.seller.domain.SellerRepository;

public class ProductService {

  private static final int OFFER_MIN_MSG_LENGTH = 100;

  private final ProductRepository productRepository;
  private final SellerRepository sellerRepository;
  private final ProductFactory productFactory;
  private final ProductDtoMapper productDtoMapper;
  private final OfferFactory offerFactory;

  public ProductService(
    ProductRepository productRepository,
    SellerRepository sellerRepository,
    ProductFactory productFactory,
    ProductDtoMapper productDtoMapper,
    OfferFactory offerFactory
  ) {
    this.productFactory = productFactory;
    this.sellerRepository = sellerRepository;
    this.productRepository = productRepository;
    this.productDtoMapper = productDtoMapper;
    this.offerFactory = offerFactory;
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

    return productDtoMapper.toProductResponseDto(foundProduct, foundSeller);
  }

  public ListProductsResponseDto fetchAllProducts(SearchProductFilterDto filter)
    throws ItemNotFoundException {
    List<Product> products = productRepository.findWithFilters(filter);
    ListProductsResponseDto listProductsResponseDto = new ListProductsResponseDto();

    for (Product product : products) {
      Seller foundSeller = sellerRepository.findById(product.getSellerId());

      listProductsResponseDto.products.add(
        productDtoMapper.toProductResponseDto(product, foundSeller)
      );
    }

    return listProductsResponseDto;
  }

  public void addOfferToProduct(CreateOfferDto createOfferDto)
    throws ItemNotFoundException, NotPermittedException, InvalidParameterException, MissingParameterException {
    Product product = productRepository.findById(createOfferDto.productId);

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

    if (product.isSold()) {
      throw new NotPermittedException(
        String.format("Impossible to make an offer on a sold product")
      );
    }

    FieldValidationUtil.validateNotEmptyNotNullString(
      createOfferDto.buyerUserName,
      "X-Buyer-Username"
    );

    if (product.hasOfferWithUsername(createOfferDto.buyerUserName)) {
      throw new NotPermittedException(
        String.format(
          "User %s already made an offer for this product",
          createOfferDto.buyerUserName
        )
      );
    }

    Offer newOffer = offerFactory.CreateOffer(createOfferDto);
    product.addOffer(newOffer);
    productRepository.save(product);
  }

  public void sellProduct(SellProductDto sellProductDto)
    throws ItemNotFoundException, NotPermittedException {
    sellerRepository.findById(sellProductDto.sellerId);
    Product productToSell = productRepository.findById(sellProductDto.productId);
    productToSell.sellToBuyer(sellProductDto.username);

    productRepository.save(productToSell);
  }

  public List<Product> getProductsByBuyer(String username) throws ItemNotFoundException {
    return productRepository.findByBuyer(username);
  }

  public List<String> getSellersUsernames(List<Product> products)
    throws ItemNotFoundException {
    List<String> sellerUserNames = new ArrayList<>();
    for (Product product : products) {
      String username = sellerRepository.findSellerName(product.getSellerId());
      sellerUserNames.add(username);
    }

    return sellerUserNames;
  }
}
