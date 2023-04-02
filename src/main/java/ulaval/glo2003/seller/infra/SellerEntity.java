package ulaval.glo2003.seller.infra;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;
import org.bson.types.ObjectId;

@Entity("Sellers")
public class SellerEntity {

  @Id
  private String id;

  private String name;
  private String birthdate;
  private String email;
  private String phoneNumber;
  private String bio;
  private String createdAt;

  public SellerEntity() {}

  public SellerEntity(
    String id,
    String name,
    String birthdate,
    String email,
    String phoneNumber,
    String bio,
    String createdAt
  ) {
    this.id = id;
    this.name = name;
    this.birthdate = birthdate;
    this.email = email;
    this.phoneNumber = phoneNumber;
    this.bio = bio;
    this.createdAt = createdAt;
  }

  public String getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getBirthdate() {
    return birthdate;
  }

  public String getEmail() {
    return email;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public String getBio() {
    return bio;
  }

  public String getCreatedAt() {
    return createdAt;
  }
}
