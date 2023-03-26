package ulaval.glo2003.product.infra;

import ulaval.glo2003.offer.domain.Offer;
import ulaval.glo2003.product.domain.Product;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ProductEntityMapper {
    public ProductEntity toProductEntity(Product product) {
        return new ProductEntity(
            product.getId().toString(),
            product.getTitle(),
            product.getDescription(),
            product.getSuggestedPrice().getValue(),
            product.getCategory().toString(),
            product.getCreatedAt().format(DateTimeFormatter.ISO_DATE),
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

    public List<OfferEntity> toOfferEntities(List<Offer> offers) {
        List<OfferEntity> offerEntities = new ArrayList<>();
        for(Offer offer : offers) {
            offerEntities.add(toOfferEntity(offer));
        }

        return offerEntities;
    }

}
