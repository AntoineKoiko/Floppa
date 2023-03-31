package ulaval.glo2003.product.infra;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;
import java.util.List;

@Entity("Products")
public class ProductEntity {

  @Id
  private String id;

  private String title;
  private String description;
  private double suggestedPrice;
  private String category;
  private String createdAt;
  private String sellerId;
  private String saleStatus;
  private List<OfferEntity> offers;

  public ProductEntity() {}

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
