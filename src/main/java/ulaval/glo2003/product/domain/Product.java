package ulaval.glo2003.product.domain;

import java.util.Date;
import java.util.UUID;

public class Product {
    private final UUID id;
    private String title;
    private String description;
    private Number suggestedPrice;
    private ProductCategory category;
    private final Date createdAt;
    private final UUID sellerId;

    public Product(
            UUID id,
            String title,
            String description,
            Number suggestedPrice,
            ProductCategory category,
            Date createdAt,
            UUID sellerId
    ){
        this.id = id;
        this.title = title;
        this.description = description;
        this.suggestedPrice = suggestedPrice;
        this.category = category;
        this.createdAt = createdAt;
        this.sellerId = sellerId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Number getSuggestedPrice() {
        return suggestedPrice;
    }

    public void setSuggestedPrice(Number suggestedPrice) {
        this.suggestedPrice = suggestedPrice;
    }

    public ProductCategory getCategory() {
        return category;
    }

    public void setCategory(ProductCategory category) {
        this.category = category;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public UUID getSellerId() {
        return sellerId;
    }

    public UUID getId() {
        return id;
    }
}
