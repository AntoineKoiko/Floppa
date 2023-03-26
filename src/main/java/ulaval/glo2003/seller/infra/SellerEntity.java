package ulaval.glo2003.seller.infra;

import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.bson.types.ObjectId;

@Entity("Sellers")
public class SellerEntity {

  @Id
  private ObjectId id;

  private String name;
  private LocalDate birthdate;
  private String email;
  private String phoneNumber;
  private String bio;
  private LocalDateTime createdAt;

  public SellerEntity(
    ObjectId id,
    String name,
    LocalDate birthdate,
    String email,
    String phoneNumber,
    String bio,
    LocalDateTime createdAt
  ) {
    this.id = id;
    this.name = name;
    this.birthdate = birthdate;
    this.email = email;
    this.phoneNumber = phoneNumber;
    this.bio = bio;
    this.createdAt = createdAt;
  }

  public ObjectId getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public LocalDate getBirthdate() {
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

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }
}
