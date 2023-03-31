package ulaval.glo2003.seller.domain;

import java.util.List;
import java.util.Optional;
import ulaval.glo2003.product.domain.Offer;
import ulaval.glo2003.product.domain.Product;

public class SellerDtoMapper {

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
    Optional<SelectedOfferDto> selectedOfferDto,
    SellerProductOffersDto sellerProductOffersDto
  ) {
    return new SellerProductDto(
      product.getId().toString(),
      product.getCreatedAt(),
      product.getTitle(),
      product.getDescription(),
      product.getSuggestedPrice(),
      product.getCategory(),
      product.getSaleStatus(),
      selectedOfferDto,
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

  public Optional<SelectedOfferDto> offerToSelectedOfferDto(Optional<Offer> offer) {
    SelectedOfferDto selectedOfferDto = offer
      .map(o -> new SelectedOfferDto(o.getBuyerUserName(), o.getAmount()))
      .orElse(null);

    return Optional.ofNullable(selectedOfferDto);
  }
}
