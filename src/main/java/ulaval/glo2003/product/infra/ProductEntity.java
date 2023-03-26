package ulaval.glo2003.product.infra;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;
import java.time.LocalDateTime;
import java.util.List;
import org.bson.types.ObjectId;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.offer.domain.Offer;
import ulaval.glo2003.product.domain.ProductCategory;
import ulaval.glo2003.product.domain.SaleStatus;

@Entity("Products")
public class ProductEntity {

  @Id
  private ObjectId id;

  private String title;
  private String description;
  private Amount suggestedPrice;
  private ProductCategory category;
  private LocalDateTime createdAt;
  private ObjectId sellerId;
  private SaleStatus saleStatus;
  private List<Offer> offers;

  public ProductEntity(
    ObjectId id,
    String title,
    String description,
    Amount suggestedPrice,
    ProductCategory category,
    LocalDateTime createdAt,
    ObjectId sellerId,
    SaleStatus saleStatus,
    List<Offer> offers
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

  public ObjectId getId() {
    return id;
  }

  public String getTitle() {
    return title;
  }

  public String getDescription() {
    return description;
  }

  public Amount getSuggestedPrice() {
    return suggestedPrice;
  }

  public ProductCategory getCategory() {
    return category;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public ObjectId getSellerId() {
    return sellerId;
  }

  public SaleStatus getSaleStatus() {
    return saleStatus;
  }

  public List<Offer> getOffers() {
    return offers;
  }
}
