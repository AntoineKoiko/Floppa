package ulaval.glo2003.product.domain;

import java.util.Date;
import java.util.UUID;

public class Product {
    private final UUID id;
    private String title;
    private String description;
    private Number suggestedPrice;
    //TODO: replace with class or enum
    private String category;
    private final UUID sellerId;
    private final Date createdAt;

    public Product(
            UUID id, String title, String description, Number suggestedPrice, String category, UUID sellerId, Date createdAt
    ) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.suggestedPrice = suggestedPrice;
        this.category = category;
        this.sellerId = sellerId;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public UUID getSellerId() {
        return sellerId;
    }
}
