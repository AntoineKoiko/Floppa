package ulaval.glo2003.integration.product.request;

public class CreateProductRequest {

  public String title;
  public String description;
  public Number suggestedPrice;
  public String category;

  public CreateProductRequest() {}

  public CreateProductRequest(
    String title,
    String description,
    Number suggestedPrice,
    String category
  ) {
    this.title = title;
    this.description = description;
    this.suggestedPrice = suggestedPrice;
    this.category = category;
  }
}
