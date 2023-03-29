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
    Optional<Amount> avgAmount = product.getOffersAvgAmount();

    assertTrue(avgAmount.isEmpty());
  }

  @Test
  void givenOffers_whenGetOfferAvgAmount_shouldReturnAvgAmount() {
    product.setOffers(offers);

    Optional<Amount> avgAmount = product.getOffersAvgAmount();

    assertTrue(avgAmount.isPresent());
    assertEquals(this.avgAmount.getValue(), avgAmount.get().getValue());
  }

  @Test
  void givenNoOffers_whenGetOfferMaxAmounts_shouldReturnOptionalEmpty() {
    Optional<Amount> maxAmount = product.getOffersMaxAmount();

    assertTrue(maxAmount.isEmpty());
  }

  @Test
  void givenNoOffers_whenGetOfferMaxAmount_shouldReturnMaxAmount() {
    product.setOffers(offers);

    Optional<Amount> maxAmount = product.getOffersMaxAmount();

    assertTrue(maxAmount.isPresent());
    assertEquals(maxAmount.get().getValue(), higherAmount.getValue());
  }

  @Test
  void givenNoOffers_whenGetOfferMinAmount_shouldReturnOptionalEmpty() {
    Optional<Amount> minAmount = product.getOffersMinAmount();

    assertTrue(minAmount.isEmpty());
  }

  @Test
  void givenNoOffers_whenGetOfferMinAmount_shouldReturnMinAmount() {
    product.setOffers(offers);

    Optional<Amount> minAmount = product.getOffersMinAmount();

    assertTrue(minAmount.isPresent());
    assertEquals(minAmount.get().getValue(), lowerAmount.getValue());
  }

  @Test
  void givenNoOffers_whenHasOfferWithUsername_shouldReturnFalse() {
    boolean hasOffer = product.hasOfferWithUsername(buyerUsername1);

    assertFalse(hasOffer);
  }

  @Test
  void givenUsername_whenHasOfferWithMatchingUsername_shouldReturnTrue() {
    product.setOffers(offers);

    boolean hasOffer = product.hasOfferWithUsername(buyerUsername1);

    assertTrue(hasOffer);
  }

  @Test
  void givenUsername_whenHasOfferWithNotMatchingUsername_shouldReturnFalse() {
    product.setOffers(offers);

    boolean hasOffer = product.hasOfferWithUsername("invalidUsername");

    assertFalse(hasOffer);
  }

  @Test
  void givenLowerPrice_whenIsPriceAcceptable_shouldReturnFalse() {
    Amount lowerPrice = new Amount(productPrice.getValue() - 1);

    boolean isPriceAcceptable = product.isPriceAcceptable(lowerPrice);

    assertFalse(isPriceAcceptable);
  }

  @Test
  void givenHigherPrice_whenIsPriceAcceptable_shouldReturnTrue() {
    Amount higherPrice = new Amount(productPrice.getValue() + 1);

    boolean isPriceAcceptable = product.isPriceAcceptable(higherPrice);

    assertTrue(isPriceAcceptable);
  }

  @Test
  void givenOneOffer_whenAddOffer_thenProductContainsOffer() {
    Offer offer = new Offer(
      "msg",
      lowerAmount,
      product.getId(),
      buyerUsername1,
      SelectedStatus.NOTSELECTED,
      LocalDateTime.now()
    );

    product.addOffer(offer);

    assertTrue(product.getOffers().contains(offer));
  }

  @Test
  void givenAnOffer_whenSellProductToBuyer_thenOfferStatusIsSold()
    throws NotPermittedException, ItemNotFoundException {
    Offer offer = new Offer(
      "msg",
      lowerAmount,
      product.getId(),
      buyerUsername1,
      SelectedStatus.NOTSELECTED,
      LocalDateTime.now()
    );

    product.addOffer(offer);
    product.sellToBuyer(offer.getBuyerUserName());

    assertEquals(SaleStatus.SOLD, product.getSaleStatus());
  }

  @Test
  void givenAlreadySoldProduct_whenSellToBuyer_thenThrowNetPermitted()
    throws NotPermittedException, ItemNotFoundException {
    Offer offer = new Offer(
      "msg",
      lowerAmount,
      product.getId(),
      buyerUsername1,
      SelectedStatus.NOTSELECTED,
      LocalDateTime.now()
    );

    product.addOffer(offer);
    product.sellToBuyer(offer.getBuyerUserName());
    Executable sellProduct = () -> product.sellToBuyer(offer.getBuyerUserName());

    assertThrows(NotPermittedException.class, sellProduct);
  }

  @Test
  void giveBuyerWithNoOffer_whenSellToBuyer_thenThrowNotFound() {
    Offer offer = new Offer(
      "msg",
      lowerAmount,
      product.getId(),
      buyerUsername1,
      SelectedStatus.NOTSELECTED,
      LocalDateTime.now()
    );

    product.addOffer(offer);
    Executable sellProduct = () -> product.sellToBuyer("Unknown buyer");

    assertThrows(ItemNotFoundException.class, sellProduct);
  }
}
