package ulaval.glo2003.product.infra;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.product.domain.Offer;
import ulaval.glo2003.product.domain.Product;
import ulaval.glo2003.product.domain.ProductCategory;
import ulaval.glo2003.product.domain.SaleStatus;
import ulaval.glo2003.product.domain.SelectedStatus;

public class ProductEntityMapper {

  public List<Product> toProducts(List<ProductEntity> productEntities) {
    List<Product> products = new ArrayList<>();
    for (ProductEntity entity : productEntities) {
      products.add(toProduct(entity));
    }

    return products;
  }

  public ProductEntity toProductEntity(Product product) {
    return new ProductEntity(
      product.getId().toString(),
      product.getTitle(),
      product.getDescription(),
      product.getSuggestedPrice().getValue(),
      product.getCategory().toString(),
      product.getCreatedAt().toString(),
      product.getSellerId().toString(),
      product.getSaleStatus().toString(),
      toOfferEntities(product.getOffers())
    );
  }

  private OfferEntity toOfferEntity(Offer offer) {
    return new OfferEntity(
      offer.getMessage(),
      offer.getAmount().getValue(),
      offer.getProductId().toString(),
      offer.getBuyerUserName(),
      offer.getSelectedStatus().toString(),
      offer.getCreatedAt().format(DateTimeFormatter.ISO_DATE)
    );
  }

  private List<OfferEntity> toOfferEntities(List<Offer> offers) {
    List<OfferEntity> offerEntities = new ArrayList<>();
    for (Offer offer : offers) {
      offerEntities.add(toOfferEntity(offer));
    }

    return offerEntities;
  }

  public Product toProduct(ProductEntity productEntity) {
    return new Product(
      UUID.fromString(productEntity.getId()),
      productEntity.getTitle(),
      productEntity.toString(),
      new Amount(productEntity.getSuggestedPrice()),
      ProductCategory.valueOf(productEntity.getCategory()),
      LocalDateTime.parse(productEntity.getCreatedAt()),
      SaleStatus.valueOf(productEntity.getSaleStatus()),
      UUID.fromString(productEntity.getSellerId()),
      toOffers(productEntity.getOffers())
    );
  }

  private Offer toOffer(OfferEntity offerEntity) {
    return new Offer(
      offerEntity.getMessage(),
      new Amount(offerEntity.getAmount()),
      UUID.fromString(offerEntity.getProductId()),
      offerEntity.getBuyerUserName(),
      SelectedStatus.valueOf(offerEntity.getSelectedStatus()),
      LocalDateTime.parse(offerEntity.getCreatedAt())
    );
  }

  private List<Offer> toOffers(List<OfferEntity> offerEntities) {
    List<Offer> offers = new ArrayList<>();
    for (OfferEntity offerEntity : offerEntities) {
      offers.add(toOffer(offerEntity));
    }

    return offers;
  }
}
