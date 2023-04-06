package ulaval.glo2003.integration.seller.response;

public class SellerProductResponse {

  public String id;
  public String createdAt;
  public String title;
  public String description;
  public double suggestedPrice;
  public String category;
  public String saleStatus;
  public Object selectedOfferDto;
  public Object offers;

  public SellerProductResponse() {}

  public SellerProductResponse(
    String id,
    String createdAt,
    String title,
    String description,
    double suggestedPrice,
    String category,
    String saleStatus,
    Object selectedOfferDto,
    Object offers
  ) {
    this.id = id;
    this.createdAt = createdAt;
    this.title = title;
    this.description = description;
    this.suggestedPrice = suggestedPrice;
    this.category = category;
    this.saleStatus = saleStatus;
    this.selectedOfferDto = selectedOfferDto;
    this.offers = offers;
  }
}
