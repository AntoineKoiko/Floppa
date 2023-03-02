package ulaval.glo2003.seller.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.PhoneNumber;

class SellerFactoryTest {

  private SellerFactory sellerFactory;

  @BeforeEach
  public void setUpSellerFactory() {
    sellerFactory = new SellerFactory();
  }

  private RegisterSellerDto createRegisterSellerDto() {
    return new RegisterSellerDto(
      "name",
      LocalDate.of(2000, 1, 1),
      new Email("email"),
      new PhoneNumber("phone"),
      "bio"
    );
  }

  @Test
  void createSeller_shouldCreateSeller() {
    //given

    //when
    Seller seller = sellerFactory.createSeller(createRegisterSellerDto());

    //then
    assertNotNull(seller);
  }

  @Test
  void createSeller_shouldCreatedDateCorrespondToRuntimeExecution() {
    //given
    LocalDateTime before = LocalDateTime.now().minusSeconds(2);

    //when
    Seller seller = sellerFactory.createSeller(createRegisterSellerDto());
    LocalDateTime after = LocalDateTime.now().plusSeconds(2);

    //then
    assertTrue(seller.getCreatedAt().isAfter(before));
    assertTrue(seller.getCreatedAt().isBefore(after));
  }

  @Test
  void createSeller_shouldContainGivenDtoInformation() {
    //given
    RegisterSellerDto registerSellerDto = createRegisterSellerDto();

    //when
    Seller seller = sellerFactory.createSeller(registerSellerDto);

    //then
    assertEquals(registerSellerDto.getName(), seller.getName());
    assertEquals(registerSellerDto.getBirthdate(), seller.getBirthdate());
    assertEquals(registerSellerDto.getEmail(), seller.getEmail());
    assertEquals(registerSellerDto.getPhoneNumber(), seller.getPhoneNumber());
    assertEquals(registerSellerDto.getBio(), seller.getBio());
  }
}
