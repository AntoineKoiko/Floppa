package ulaval.glo2003.product.domain;

import java.util.Date;
import java.util.UUID;

public class ProductDto {
    private final UUID id;
    private final Date createdAt;
    private String title;
    private String description;
    private Number suggestedPrice;
    private String category;

    public ProductDto(UUID id, Date createdAt, String title, String description, Number suggestedPrice, String category) {
        this.id = id;
        this.createdAt = createdAt;
        this.title = title;
        this.description = description;
        this.suggestedPrice = suggestedPrice;
        this.category = category;
    }

    public UUID getId() {
        return id;
    }

    public Date getCreatedAt() {
        return createdAt;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
