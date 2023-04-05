package ulaval.glo2003.integration.seller.request;

public class CreateSellerRequest {

  public String name;
  public String birthdate;
  public String email;
  public String phoneNumber;
  public String bio;

  public CreateSellerRequest() {}

  public CreateSellerRequest(
    String name,
    String birthdate,
    String email,
    String phoneNumber,
    String bio
  ) {
    this.name = name;
    this.birthdate = birthdate;
    this.email = email;
    this.phoneNumber = phoneNumber;
    this.bio = bio;
  }
}
