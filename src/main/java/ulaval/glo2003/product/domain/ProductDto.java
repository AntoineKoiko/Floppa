package ulaval.glo2003.product.domain;

import java.util.Date;
import java.util.UUID;

public class ProductDto {
    public final UUID id;
    public final Date createdAt;
    public String title;
    public String description;
    public double suggestedPrice;
    public String category;

    public ProductDto(UUID id, Date createdAt, String title, String description, double suggestedPrice, String category) {
        this.id = id;
        this.createdAt = createdAt;
        this.title = title;
        this.description = description;
        this.suggestedPrice = suggestedPrice;
        this.category = category;
    }
}
