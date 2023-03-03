package ulaval.glo2003.seller.domain;

import java.util.List;
import ulaval.glo2003.offer.domain.Offer;
import ulaval.glo2003.product.domain.Product;
import ulaval.glo2003.seller.domain.dto.FetchSellerResponseDto;
import ulaval.glo2003.seller.domain.dto.OfferDto;
import ulaval.glo2003.seller.domain.dto.SellerProductDto;
import ulaval.glo2003.seller.domain.dto.SellerProductOffersDto;

public class SellerDtoAssembler {

  public FetchSellerResponseDto toFetchSellerResponseDto(
    Seller seller,
    List<SellerProductDto> products
  ) {
    return new FetchSellerResponseDto(
      seller.getId(),
      seller.getCreatedAt(),
      seller.getName(),
      seller.getBirthdate(),
      seller.getEmail().toString(),
      seller.getPhoneNumber(),
      seller.getBio(),
      products
    );
  }

  public OfferDto productOfferToDto(Offer offer) {
    return new OfferDto(
      offer.getBuyerUserName(),
      offer.getCreatedAt(),
      offer.getAmount(),
      offer.getMessage()
    );
  }

  public SellerProductDto productToDto(
    Product product,
    SellerProductOffersDto sellerProductOffersDto
  ) {
    return new SellerProductDto(
      product.getId().toString(),
      product.getCreatedAt(),
      product.getTitle(),
      product.getDescription(),
      product.getSuggestedPrice(),
      product.getCategory(),
      sellerProductOffersDto
    );
  }

  public SellerProductOffersDto sellerProductOffersToDto(
    int numberOfOffers,
    OfferStatistics offerStatistics,
    List<OfferDto> productOffersDto
  ) {
    return new SellerProductOffersDto(
      numberOfOffers,
      offerStatistics.avgAmount,
      offerStatistics.minAmount,
      offerStatistics.maxAmount,
      productOffersDto
    );
  }
}
