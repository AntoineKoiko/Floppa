package ulaval.glo2003.product.api;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.buyer.domain.OfferHistoryDto;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.common.FieldValidationUtil;
import ulaval.glo2003.product.domain.*;

public class ProductAssembler {

  public ProductDto sellProductRequestToDto(
    ProductRequest productRequest,
    String sellerId
  ) throws InvalidParameterException, MissingParameterException, ItemNotFoundException {
    if (sellerId == null) {
      throw new MissingParameterException("Parameter X-Seller-Id is null");
    }

    if (!FieldValidationUtil.validateUUID(sellerId)) {
      throw new ItemNotFoundException("Seller not found");
    }

    UUID sellerIdUUID = UUID.fromString(sellerId);

    String title = FieldValidationUtil.validateNotEmptyNotNullString(
      productRequest.title,
      "title"
    );
    String description = FieldValidationUtil.validateNotEmptyNotNullString(
      productRequest.description,
      "description"
    );
    ProductCategory productCategory = FieldValidationUtil.validateProductCategory(
      productRequest.category,
      "category"
    );

    FieldValidationUtil.validateNotNull(productRequest.suggestedPrice, "suggestedPrice");

    Amount suggestedPrice = new Amount(productRequest.suggestedPrice.doubleValue());

    if (!suggestedPrice.greaterThanOrEq(new Amount(1))) {
      throw new InvalidParameterException("Field suggestedPrice must be 1$ or above");
    }

    return new ProductDto(
      title,
      description,
      suggestedPrice,
      productCategory,
      sellerIdUUID
    );
  }

  public SearchProductFilterDto sellProductRequestToDto(
    Optional<String> sellerId,
    Optional<String> title,
    Optional<String> category,
    Optional<String> minimumPrice,
    Optional<String> maximumPrice
  ) throws InvalidParameterException, MissingParameterException {
    Optional<ProductCategory> productCategory = Optional.empty();
    Optional<Amount> minPrice = Optional.empty();
    Optional<Amount> maxPrice = Optional.empty();

    if (category.isPresent()) productCategory =
      Optional.ofNullable(
        FieldValidationUtil.validateProductCategory(category.get(), "category")
      );
    if (minimumPrice.isPresent()) {
      try {
        minPrice = Optional.of(new Amount(Double.parseDouble(minimumPrice.get())));
      } catch (NumberFormatException e) {
        throw new InvalidParameterException("Field minimumPrice must be a number");
      }
    }

    if (maximumPrice.isPresent()) {
      try {
        maxPrice = Optional.of(new Amount(Double.parseDouble(maximumPrice.get())));
      } catch (NumberFormatException e) {
        throw new InvalidParameterException("Field maximumPrice must be a number");
      }
    }

    Optional<UUID> sellerIdUUID = Optional.empty();

    if (sellerId.isPresent()) {
      if (!FieldValidationUtil.validateUUID(sellerId.get())) {
        sellerIdUUID = Optional.of(UUID.randomUUID()); // TODO: handle uuid as string to handle this case
      } else {
        sellerIdUUID = Optional.of(UUID.fromString(sellerId.get()));
      }
    }

    return new SearchProductFilterDto(
      sellerIdUUID,
      title,
      productCategory,
      minPrice,
      maxPrice
    );
  }

  public SellProductDto sellProductRequestToDto(
    SellProductRequest sellProductRequest,
    UUID productId,
    UUID sellerId
  ) throws MissingParameterException {
    FieldValidationUtil.validateNotNull(sellProductRequest.username, "username");
    FieldValidationUtil.validateNotNull(productId, "productId");
    FieldValidationUtil.validateNotNull(sellerId, "sellerId");

    return new SellProductDto(sellProductRequest.username, productId, sellerId);
  }

  public List<OfferHistoryDto> productToOfferHistoryDto(
    List<Product> products,
    List<String> sellersUsernames,
    String buyerUserName
  ) {
    List<OfferHistoryDto> offerHistory = new ArrayList<>();

    for (int i = 0; i < products.size(); i++) {
      Product product = products.get(i);
      String productSellerUsername = sellersUsernames.get(i);
      Offer buyerOffer = product
        .getOffers()
        .stream()
        .filter(o -> o.getBuyerUserName().equals(buyerUserName))
        .findFirst()
        .orElseThrow(() ->
          new RuntimeException("Product list does not match sellerUsernames list")
        );

      offerHistory.add(
        new OfferHistoryDto(
          product.getTitle(),
          productSellerUsername,
          buyerOffer.getAmount().getValue(),
          buyerOffer.getCreatedAt().toString(),
          buyerOffer.getSelectedStatus().toString()
        )
      );
    }

    return offerHistory;
  }
}
