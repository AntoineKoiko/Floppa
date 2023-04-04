package ulaval.glo2003.seller.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.PhoneNumber;
import ulaval.glo2003.product.domain.Offer;

public class Seller {

  private final UUID id;
  private String name;
  private LocalDate birthdate;
  private Email email;
  private PhoneNumber phoneNumber;
  private String bio;
  private final LocalDateTime createdAt;

  public Seller(
    UUID id,
    String name,
    LocalDate birthdate,
    Email email,
    PhoneNumber phoneNumber,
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

  public UUID getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public LocalDate getBirthdate() {
    return birthdate;
  }

  public Email getEmail() {
    return email;
  }

  public PhoneNumber getPhoneNumber() {
    return phoneNumber;
  }

  public String getBio() {
    return bio;
  }

  public LocalDateTime getCreatedAt() {
    return createdAt;
  }

  @Override
  public boolean equals(Object object) {
    if (!(object instanceof Seller)) {
      return false;
    }

    Seller other = (Seller) object;

    return (
      id.equals(other.id) &&
      name.equals(other.name) &&
      birthdate.equals(other.birthdate) &&
      email.toString().equals(other.email.toString()) &&
      phoneNumber.toString().equals(other.phoneNumber.toString()) &&
      bio.equals(other.bio) &&
      createdAt.equals(other.createdAt)
    );
  }
}
