package ulaval.glo2003.product.domain;

import java.time.LocalDateTime;
import java.util.*;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.NotPermittedException;
import ulaval.glo2003.common.Amount;

public class Product {

  private final UUID id;
  private String title;
  private String description;
  private Amount suggestedPrice;
  private ProductCategory category;
  private final LocalDateTime createdAt;
  private final UUID sellerId;
  private SaleStatus saleStatus;
  private List<Offer> offers;

  public Product(
    UUID id,
    String title,
    String description,
    Amount suggestedPrice,
    ProductCategory category,
    LocalDateTime createdAt,
    SaleStatus saleStatus,
    UUID sellerId,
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

  public ProductCategory getCategory() {
    return category;
  }

  public void setCategory(ProductCategory category) {
    this.category = category;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  public UUID getSellerId() {
    return sellerId;
  }

  public void setSaleStatusToSold() {
    saleStatus = SaleStatus.sold;
  }

  public SaleStatus getSaleStatus() {
    return saleStatus;
  }

  public UUID getId() {
    return id;
  }

  public void setOffers(List<Offer> offers) {
    this.offers = offers;
  }

  public List<Offer> getOffers() {
    return offers;
  }

  public void addOffer(Offer offer) {
    offers.add(offer);
  }

  public int getNumberOfOffers() {
    return offers.size();
  }

  public Optional<Amount> getOffersAvgAmount() {
    if (this.getNumberOfOffers() == 0) {
      return Optional.empty();
    }

    double totalOffersAmount = offers
      .stream()
      .map(offer -> offer.getAmount().getValue())
      .reduce(Double::sum)
      .orElse(0.0);

    double averageOffersAmount = totalOffersAmount / (double) offers.size();
    double truncatedAmount = truncateDoubleValueToTwoDecimals(averageOffersAmount);

    return Optional.of(new Amount(truncatedAmount));
  }

  public Optional<Amount> getOffersMaxAmount() {
    if (this.getNumberOfOffers() == 0) {
      return Optional.empty();
    }

    double maxAmount = offers
      .stream()
      .map(offer -> offer.getAmount().getValue())
      .reduce(Double::max)
      .orElse(0.0);

    return Optional.of(new Amount(maxAmount));
  }

  public Optional<Amount> getOffersMinAmount() {
    if (this.getNumberOfOffers() == 0) {
      return Optional.empty();
    }

    double minAmount = offers
      .stream()
      .map(offer -> offer.getAmount().getValue())
      .reduce(Double::min)
      .orElse(0.0);

    return Optional.of(new Amount(minAmount));
  }

  public boolean hasOfferWithUsername(String username) {
    return offers.stream().anyMatch(offer -> offer.getBuyerUserName().equals(username));
  }

  public boolean isPriceAcceptable(Amount amount) {
    return amount.greaterThanOrEq(suggestedPrice);
  }

  private double truncateDoubleValueToTwoDecimals(double value) {
    value = value * Math.pow(10, 2);
    value = Math.floor(value);
    value = value / Math.pow(10, 2);

    return value;
  }

  public boolean isSold() {
    return saleStatus.equals(SaleStatus.sold);
  }

  public Offer sellToBuyer(String buyerUsername)
    throws NotPermittedException, ItemNotFoundException {
    if (isSold()) {
      throw new NotPermittedException("Item has already been sold");
    }

    Offer offer = offers
      .stream()
      .filter(o -> o.getBuyerUserName().equals(buyerUsername))
      .findFirst()
      .orElseThrow(() ->
        new ItemNotFoundException("The buyer does not have an offer on this product")
      );

    offer.setStatusToSelected();
    setSaleStatusToSold();
    return offer;
  }

  public Optional<Offer> getSelectedOffer() {
    return offers
      .stream()
      .filter(offer -> offer.getSelectedStatus().equals(SelectedStatus.selected))
      .findFirst();
  }

  @Override
  public boolean equals(Object object) {
    if (!(object instanceof Product)) {
      return false;
    }

    Product other = (Product) object;

    return (
      id.equals(other.id) &&
      title.equals(other.title) &&
      description.equals(other.description) &&
      suggestedPrice.getValue() == suggestedPrice.getValue() &&
      category.equals(other.category) &&
      createdAt.equals(other.createdAt) &&
      sellerId.equals(other.sellerId) &&
      saleStatus.equals(other.saleStatus) &&
      offerListsAreEqual(other.offers)
    );
  }

  private boolean offerListsAreEqual(List<Offer> otherOffers) {
    if (offers.size() != otherOffers.size()) {
      return false;
    }

    for (int i = 0; i < offers.size(); i++) {
      if (!offers.get(i).equals(otherOffers.get(i))) {
        return false;
      }
    }

    return true;
  }
}
