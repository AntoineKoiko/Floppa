package ulaval.glo2003.product.domain;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

import jakarta.ws.rs.NotFoundException;
import java.time.LocalDateTime;
import java.util.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.mockito.Mockito;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.NotPermittedException;
import ulaval.glo2003.common.Amount;

class ProductTest {

  private List<Offer> offers;
  private List<Offer> productOffers = new ArrayList<>();
  private Product product;
  private final String buyerUsername1 = "buyerUsername1";
  private final Amount lowerAmount = new Amount(10);
  private final Amount higherAmount = new Amount(100);
  private final Amount avgAmount = new Amount(55);
  private final Amount productPrice = new Amount(5);

  @BeforeEach
  public void setup() {
    UUID productId = UUID.randomUUID();
    product =
      new Product(
        productId,
        "description",
        "title",
        productPrice,
        ProductCategory.housing,
        LocalDateTime.now(),
        SaleStatus.ONGOING,
        UUID.randomUUID(),
        productOffers
      );
    offers = new ArrayList<>();

    Offer offer1 = new Offer(
      "msg",
      lowerAmount,
      productId,
      buyerUsername1,
      SelectedStatus.NOTSELECTED,
      LocalDateTime.now()
    );
    Offer offer2 = new Offer(
      "msg",
      higherAmount,
      productId,
      "buyerUsername2",
      SelectedStatus.NOTSELECTED,
      LocalDateTime.now()
    );

    offers.add(offer1);
    offers.add(offer2);
  }

  @Test
  void givenNoOffers_whenGetOfferAvgAmount_shouldReturnOptionalEmpty() {
    //given

    //when
    Optional<Amount> avgAmount = product.getOffersAvgAmount();

    //then
    assertTrue(avgAmount.isEmpty());
  }

  @Test
  void givenOffers_whenGetOfferAvgAmount_shouldReturnAvgAmount() {
    //given
    product.setOffers(offers);

    //when
    Optional<Amount> avgAmount = product.getOffersAvgAmount();

    //then
    assertTrue(avgAmount.isPresent());
    assertEquals(this.avgAmount.getValue(), avgAmount.get().getValue());
  }

  @Test
  void givenNoOffers_whenGetOfferMaxAmounts_shouldReturnOptionalEmpty() {
    //given

    //when
    Optional<Amount> maxAmount = product.getOffersMaxAmount();

    //then
    assertTrue(maxAmount.isEmpty());
  }

  @Test
  void givenNoOffers_whenGetOfferMaxAmount_shouldReturnMaxAmount() {
    //given
    product.setOffers(offers);

    //when
    Optional<Amount> maxAmount = product.getOffersMaxAmount();

    //then
    assertTrue(maxAmount.isPresent());
    assertEquals(maxAmount.get().getValue(), higherAmount.getValue());
  }

  @Test
  void givenNoOffers_whenGetOfferMinAmount_shouldReturnOptionalEmpty() {
    //given

    //when
    Optional<Amount> minAmount = product.getOffersMinAmount();

    //then
    assertTrue(minAmount.isEmpty());
  }

  @Test
  void givenNoOffers_whenGetOfferMinAmount_shouldReturnMinAmount() {
    //given
    product.setOffers(offers);

    //when
    Optional<Amount> minAmount = product.getOffersMinAmount();

    //then
    assertTrue(minAmount.isPresent());
    assertEquals(minAmount.get().getValue(), lowerAmount.getValue());
  }

  @Test
  void givenNoOffers_whenHasOfferWithUsername_shouldReturnFalse() {
    //given

    //when
    boolean hasOffer = product.hasOfferWithUsername(buyerUsername1);

    //then
    assertFalse(hasOffer);
  }

  @Test
  void givenUsername_whenHasOfferWithMatchingUsername_shouldReturnTrue() {
    //given
    product.setOffers(offers);

    //when
    boolean hasOffer = product.hasOfferWithUsername(buyerUsername1);

    //then
    assertTrue(hasOffer);
  }

  @Test
  void givenUsername_whenHasOfferWithNotMatchingUsername_shouldReturnFalse() {
    //given
    product.setOffers(offers);

    //when
    boolean hasOffer = product.hasOfferWithUsername("invalidUsername");

    //then
    assertFalse(hasOffer);
  }

  @Test
  void givenLowerPrice_whenIsPriceAcceptable_shouldReturnFalse() {
    //given
    Amount lowerPrice = new Amount(productPrice.getValue() - 1);

    //when
    boolean isPriceAcceptable = product.isPriceAcceptable(lowerPrice);

    //then
    assertFalse(isPriceAcceptable);
  }

  @Test
  void givenHigherPrice_whenIsPriceAcceptable_shouldReturnTrue() {
    //given
    Amount higherPrice = new Amount(productPrice.getValue() + 1);

    //when
    boolean isPriceAcceptable = product.isPriceAcceptable(higherPrice);

    //then
    assertTrue(isPriceAcceptable);
  }

  @Test
  void givenOneOffer_whenAddOffer_thenProductContainsOffer() {
    //given
    Offer offer = new Offer(
      "msg",
      lowerAmount,
      product.getId(),
      buyerUsername1,
      SelectedStatus.NOTSELECTED,
      LocalDateTime.now()
    );

    //when
    product.addOffer(offer);

    //then
    assertTrue(product.getOffers().contains(offer));
  }

  @Test
  void givenAnOffer_whenSellProductToBuyer_thenOfferStatusIsSold()
    throws NotPermittedException, ItemNotFoundException {
    //given
    Offer offer = new Offer(
      "msg",
      lowerAmount,
      product.getId(),
      buyerUsername1,
      SelectedStatus.NOTSELECTED,
      LocalDateTime.now()
    );

    //when
    product.addOffer(offer);
    product.sellToBuyer(offer.getBuyerUserName());

    //then
    assertEquals(SaleStatus.SOLD, product.getSaleStatus());
  }

  @Test
  void givenAlreadySoldProduct_whenSellToBuyer_thenThrowNetPermitted()
    throws NotPermittedException, ItemNotFoundException {
    //given
    Offer offer = new Offer(
      "msg",
      lowerAmount,
      product.getId(),
      buyerUsername1,
      SelectedStatus.NOTSELECTED,
      LocalDateTime.now()
    );

    //when
    product.addOffer(offer);
    product.sellToBuyer(offer.getBuyerUserName());
    Executable sellProduct = () -> product.sellToBuyer(offer.getBuyerUserName());

    //then
    assertThrows(NotPermittedException.class, sellProduct);
  }

  @Test
  void giveBuyerWithNoOffer_whenSellToBuyer_thenThrowNotFound() {
    //given
    Offer offer = new Offer(
      "msg",
      lowerAmount,
      product.getId(),
      buyerUsername1,
      SelectedStatus.NOTSELECTED,
      LocalDateTime.now()
    );

    //when
    product.addOffer(offer);
    Executable sellProduct = () -> product.sellToBuyer("Unknown buyer");

    //then
    assertThrows(ItemNotFoundException.class, sellProduct);
  }
}
