package ulaval.glo2003.integration.seller.response;

public class SellerWithProcutResponse {

  public String id;
  public String createdAt;
  public String name;
  public String birthdate;
  public String email;
  public String phoneNumber;
  public String bio;
  public SellerProductResponse[] products;

  public SellerWithProcutResponse() {}

  public SellerWithProcutResponse(
    String id,
    String createdAt,
    String name,
    String birthdate,
    String email,
    String phoneNumber,
    String bio,
    SellerProductResponse[] products
  ) {
    this.id = id;
    this.name = name;
    this.birthdate = birthdate;
    this.email = email.toString();
    this.phoneNumber = phoneNumber.toString();
    this.bio = bio;
    this.createdAt = createdAt;
    this.products = products;
  }
}
