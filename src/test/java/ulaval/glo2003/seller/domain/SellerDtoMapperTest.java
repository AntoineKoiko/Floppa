package ulaval.glo2003.seller.domain;

import static com.google.common.truth.Truth.assertThat;
import static com.google.common.truth.Truth8.assertThat;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.PhoneNumber;
import ulaval.glo2003.product.domain.Offer;
import ulaval.glo2003.product.domain.Product;
import ulaval.glo2003.product.domain.ProductCategory;
import ulaval.glo2003.product.domain.SaleStatus;
import ulaval.glo2003.product.domain.SelectedStatus;

class SellerDtoMapperTest {

  private final String message =
    "Hodor. Hodor hodor, hodor. Hodor hodor hodor hodor hodor. Hodor. Hodor! Hodor hodor, hodor; hodor hodor hodor.";
  private final String sellerName = "Seller Name";
  private final LocalDate birthdate = LocalDate.now().minusYears(23);
  private final Amount amount = new Amount(9.69);
  private final UUID productId = UUID.randomUUID();
  private final UUID sellerId = UUID.randomUUID();
  private final String buyerUserName = "User Name";
  private final Email email = new Email("email@gmail.com");
  private final PhoneNumber phoneNumber = new PhoneNumber("14181234567");
  private final LocalDateTime createdAt = LocalDateTime.now();
  private final String title = "Nice hairbrush";
  private final String description = "Pink and all.";
  private final Amount suggestedPrice = new Amount(34.21);
  private final ProductCategory category = ProductCategory.beauty;
  private final SaleStatus saleStatus = SaleStatus.ONGOING;
  private final SelectedStatus selectedStatus = SelectedStatus.NOTSELECTED;

  private SellerDtoMapper sellerDtoMapper;

  @BeforeEach
  public void SetUp() {
    sellerDtoMapper = new SellerDtoMapper();
  }

  @Test
  void productOfferToDtoReturnOfferDto() {
    Offer offer = new Offer(
      message,
      amount,
      productId,
      buyerUserName,
      selectedStatus,
      createdAt
    );

    OfferDto offerDto = sellerDtoMapper.productOfferToDto(offer);

    assertThat(offerDto.message).isEqualTo(message);
    assertThat(offerDto.username).isEqualTo(buyerUserName);
    assertThat(offerDto.amount).isEqualTo(amount.getValue());
    assertThat(offerDto.createdAt).isEqualTo(createdAt.toString());
  }

  @Test
  void toFetchSellerResponseDtoReturnFetchSellerResponseDto() {
    Optional<Amount> optionalAmount = Optional.of(amount);
    List<SellerProductDto> products = new ArrayList<>();
    List<OfferDto> offers = new ArrayList<>();
    Seller seller = new Seller(
      sellerId,
      sellerName,
      birthdate,
      email,
      phoneNumber,
      message,
      createdAt
    );
    Offer offer = new Offer(
      message,
      amount,
      productId,
      buyerUserName,
      selectedStatus,
      createdAt
    );
    OfferDto offerDto = sellerDtoMapper.productOfferToDto(offer);
    offers.add(offerDto);
    SellerProductOffersDto sellerProductOffersDto = new SellerProductOffersDto(
      1,
      optionalAmount,
      optionalAmount,
      optionalAmount,
      offers
    );

    Optional<SelectedOfferDto> selectedOfferDto = Optional.ofNullable(
      new SelectedOfferDto("Joe", new Amount(5))
    );

    products.add(
      new SellerProductDto(
        productId.toString(),
        createdAt,
        title,
        description,
        suggestedPrice,
        category,
        saleStatus,
        selectedOfferDto,
        sellerProductOffersDto
      )
    );

    FetchSellerResponseDto fetchSellerResponseDto = sellerDtoMapper.toFetchSellerResponseDto(
      seller,
      products
    );

    assertThat(fetchSellerResponseDto.name).isEqualTo(sellerName);
    assertThat(fetchSellerResponseDto.id).isEqualTo(sellerId);
    assertThat(fetchSellerResponseDto.bio).isEqualTo(message);
    assertThat(fetchSellerResponseDto.email).isEqualTo(email.toString());
    assertThat(fetchSellerResponseDto.phoneNumber).isEqualTo(phoneNumber.toString());
    assertThat(fetchSellerResponseDto.birthdate).isEqualTo(birthdate.toString());
    assertThat(fetchSellerResponseDto.createdAt).isEqualTo(createdAt.toString());
    assertThat(fetchSellerResponseDto.products).isEqualTo(products);
  }

  @Test
  void sellerProductOffersToDtoReturnSellerProductDto() {
    List<OfferDto> offers = new ArrayList<>();
    Offer offer = new Offer(
      message,
      amount,
      productId,
      buyerUserName,
      selectedStatus,
      createdAt
    );
    OfferDto offerDto = sellerDtoMapper.productOfferToDto(offer);
    offers.add(offerDto);
    Optional<Amount> optionalAmount = Optional.of(amount);
    OfferStatistics offerStatistics = new OfferStatistics(
      optionalAmount,
      optionalAmount,
      optionalAmount
    );

    SellerProductOffersDto sellerProductOffersDto = sellerDtoMapper.sellerProductOffersToDto(
      1,
      offerStatistics,
      offers
    );

    assertThat(sellerProductOffersDto.count).isEqualTo(1);
    assertThat(sellerProductOffersDto.items).isEqualTo(offers);
    assertThat(sellerProductOffersDto.avgAmount).isEqualTo(amount.getValue());
    assertThat(sellerProductOffersDto.minAmount).isEqualTo(amount.getValue());
    assertThat(sellerProductOffersDto.maxAmount).isEqualTo(amount.getValue());
  }

  @Test
  void productToDtoReturnSellerProductDto() {
    Optional<Amount> optionalAmount = Optional.of(amount);
    List<OfferDto> offers = new ArrayList<>();
    Offer offer = new Offer(
      message,
      amount,
      productId,
      buyerUserName,
      selectedStatus,
      createdAt
    );
    OfferDto offerDto = sellerDtoMapper.productOfferToDto(offer);
    offers.add(offerDto);

    SellerProductOffersDto sellerProductOffersDto = new SellerProductOffersDto(
      1,
      optionalAmount,
      optionalAmount,
      optionalAmount,
      offers
    );

    Optional<SelectedOfferDto> selectedOfferDto = Optional.ofNullable(
      new SelectedOfferDto("Joe", new Amount(5))
    );

    Product product = new Product(
      productId,
      title,
      description,
      amount,
      category,
      createdAt,
      saleStatus,
      sellerId,
      new ArrayList<>()
    );

    SellerProductDto sellerProductDto = sellerDtoMapper.productToDto(
      product,
      selectedOfferDto,
      sellerProductOffersDto
    );

    assertThat(sellerProductDto.category).isEqualTo(category);
    assertThat(sellerProductDto.id).isEqualTo(productId.toString());
    assertThat(sellerProductDto.title).isEqualTo(title);
    assertThat(sellerProductDto.description).isEqualTo(description);
    assertThat(sellerProductDto.createdAt).isEqualTo(createdAt.toString());
    assertThat(sellerProductDto.suggestedPrice).isEqualTo(amount.getValue());
    assertThat(sellerProductDto.offers).isEqualTo(sellerProductOffersDto);
    assertThat(sellerProductDto.selectedOfferDto.amount)
      .isEqualTo(selectedOfferDto.get().amount);
    assertThat(sellerProductDto.selectedOfferDto.username)
      .isEqualTo(selectedOfferDto.get().username);
  }
}
