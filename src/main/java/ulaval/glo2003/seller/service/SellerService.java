package ulaval.glo2003.seller.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.common.FieldValidationUtil;
import ulaval.glo2003.offer.domain.Offer;
import ulaval.glo2003.offer.domain.OfferRepository;
import ulaval.glo2003.product.domain.Product;
import ulaval.glo2003.product.service.ProductService;
import ulaval.glo2003.seller.domain.*;

public class SellerService {

  private final SellerRepository sellerRepository;
  private final OfferRepository offerRepository;
  private final SellerFactory sellerFactory;
  private final ProductService productService;
  private final SellerDtoMapper sellerDtoMapper;

  public SellerService(
    SellerRepository sellerRepository,
    OfferRepository offerRepository,
    SellerFactory sellerFactory,
    ProductService productService,
    SellerDtoMapper sellerDtoMapper
  ) {
    this.sellerRepository = sellerRepository;
    this.offerRepository = offerRepository;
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

  public FetchSellerResponseDto fetchSeller(String value) throws ItemNotFoundException {
    if (!FieldValidationUtil.validateUUID(value)) throw new ItemNotFoundException(
      "Unknown seller"
    );
    UUID sellerId = UUID.fromString(value);
    Seller seller = sellerRepository.findById(sellerId);
    List<Product> sellersProducts = productService.fetchSellerProduct(sellerId);
    List<SellerProductDto> sellersProductsDto = sellersProductsToDto(sellersProducts);

    return sellerDtoMapper.toFetchSellerResponseDto(seller, sellersProductsDto);
  }

  private List<SellerProductDto> sellersProductsToDto(List<Product> products) {
    List<SellerProductDto> sellerProductDtos = new ArrayList<>();

    for (Product product : products) {
      List<Offer> productOffers = offerRepository.findOffersByProductId(product.getId());
      List<OfferDto> productOffersDto = getProductOffersToDto(productOffers);
      product.setOffers(productOffers);
      Optional<Offer> selectedOffer = offerRepository.findSelectedOffer(product.getId());

      Optional<SelectedOfferDto> selectedOfferDto = sellerDtoMapper.offerToSelectedOfferDto(
        selectedOffer
      );

      OfferStatistics offerStatistics = new OfferStatistics(
        product.getOffersAvgAmount(),
        product.getOffersMinAmount(),
        product.getOffersMaxAmount()
      );

      SellerProductOffersDto sellerProductOffersDto = sellerDtoMapper.sellerProductOffersToDto(
        getNumberOfOffers(productOffersDto),
        offerStatistics,
        productOffersDto
      );

      sellerProductDtos.add(
        sellerDtoMapper.productToDto(product, selectedOfferDto, sellerProductOffersDto)
      );
    }

    return sellerProductDtos;
  }

  private List<OfferDto> getProductOffersToDto(List<Offer> offers) {
    List<OfferDto> offersDtos = new ArrayList<>();

    for (Offer offer : offers) {
      offersDtos.add(sellerDtoMapper.productOfferToDto(offer));
    }

    return offersDtos;
  }

  private int getNumberOfOffers(List<OfferDto> offers) {
    return offers.size();
  }
}
