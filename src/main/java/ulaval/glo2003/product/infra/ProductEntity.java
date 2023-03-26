package ulaval.glo2003.product.infra;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;
import ulaval.glo2003.offer.domain.Offer;

import java.util.List;

@Entity("Products")
public class ProductEntity {
    @Id
    private final String id;
    private final String title;
    private final String description;
    private final double suggestedPrice;
    private final String category;
    private final String createdAt;
    private final String sellerId;
    private final String saleStatus;
    private final List<OfferEntity> offers;

    public ProductEntity(
            String id,
            String title,
            String description,
            double suggestedPrice,
            String category,
            String createdAt,
            String sellerId,
            String saleStatus,
            List<OfferEntity> offers
    ) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.suggestedPrice = suggestedPrice;
        this.category = category;
        this.createdAt = createdAt;
        this.sellerId = sellerId;
        this.saleStatus = saleStatus;
        this.offers = offers;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public double getSuggestedPrice() {
        return suggestedPrice;
    }

    public String getCategory() {
        return category;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public String getSellerId() {
        return sellerId;
    }

    public String getSaleStatus() {
        return saleStatus;
    }

    public List<OfferEntity> getOffers() {
        return offers;
    }
}
