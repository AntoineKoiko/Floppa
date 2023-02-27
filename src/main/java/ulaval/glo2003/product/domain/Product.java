package ulaval.glo2003.product.domain;

import java.util.*;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.offer.domain.Offer;

public class Product {

  private final UUID id;
  private String title;
  private String description;
  private Amount suggestedPrice;
  private ProductCategory category;
  private final Date createdAt;
  private final UUID sellerId;
  private List<Offer> offers;

  public Product(
    UUID id,
    String title,
    String description,
    Amount suggestedPrice,
    ProductCategory category,
    Date createdAt,
    UUID sellerId
  ) {
    this.id = id;
    this.title = title;
    this.description = description;
    this.suggestedPrice = suggestedPrice;
    this.category = category;
    this.createdAt = createdAt;
    this.sellerId = sellerId;
    this.offers = new ArrayList<>();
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

  public Amount getSuggestedPrice() {
    return suggestedPrice;
  }

  public void setSuggestedPrice(Amount suggestedPrice) {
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

  public List<Offer> getOffers() {
    return offers;
  }

  public void setOffers(List<Offer> offers) {
    this.offers = offers;
  }

  public int getNumberOfOffers() {
    return offers.size();
  }

  public Optional<Amount> getOffersAvgAmount() {
    Amount offerAvgAmount = null;

    if (this.getNumberOfOffers() == 0) {
      return Optional.empty();
    }

    double totalOffersAmount = offers
      .stream()
      .map(offer -> offer.getAmount().getValue())
      .reduce(Double::sum)
      .orElse(0.0);

    double averageOffersAmount = totalOffersAmount / (double) offers.size();
    offerAvgAmount = new Amount(averageOffersAmount);
    return Optional.of(offerAvgAmount);
  }

  public Optional<Amount> getOffersMaxAmount() {
    Amount offerMaxAmount = null;

    if (this.getNumberOfOffers() == 0) {
      return Optional.empty();
    }

    double maxAmount = offers
      .stream()
      .map(offer -> offer.getAmount().getValue())
      .reduce(Double::max)
      .orElse(0.0);
    offerMaxAmount = new Amount(maxAmount);

    return Optional.of(offerMaxAmount);
  }

  public Optional<Amount> getOffersMinAmount() {
    Amount offerMinAmount = null;

    if (this.getNumberOfOffers() == 0) {
      return Optional.empty();
    }

    double minAmount = offers
      .stream()
      .map(offer -> offer.getAmount().getValue())
      .reduce(Double::min)
      .orElse(0.0);
    offerMinAmount = new Amount(minAmount);

    return Optional.of(offerMinAmount);
  }

  public boolean hasOfferWithUsername(String username) {
    return offers.stream().anyMatch(offer -> offer.getBuyerUserName().equals(username));
  }

  public boolean isPriceAcceptable(Amount amount) {
    return amount.greaterThanOrEq(suggestedPrice);
  }
}
