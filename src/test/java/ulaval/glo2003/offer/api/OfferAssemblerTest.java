package ulaval.glo2003.offer.api;

import static com.google.common.truth.Truth.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.offer.domain.Offer;
import ulaval.glo2003.product.api.CreateOfferRequest;
import ulaval.glo2003.product.domain.CreateOfferDto;

class OfferAssemblerTest {

  private OfferAssembler offerAssembler;
  private CreateOfferRequest createOfferRequest;
  private String buyerUsername = "Joe";
  private UUID validproductId = UUID.randomUUID();
  private UUID invalidProductId = null;
  private String validMessage = "A message";
  private String invalidMessage = "";
  private Number validAmount = 2;
  private Number invalidAmount = null;

  @BeforeEach
  void setUp() {
    offerAssembler = new OfferAssembler();
    createOfferRequest = new CreateOfferRequest();
  }

  @Test
  void givenValidInformation_whenToDto_expectCreateOfferDto()
    throws InvalidParameterException, MissingParameterException {
    createOfferRequest.message = validMessage;
    createOfferRequest.amount = validAmount;

    CreateOfferDto createOfferDto = offerAssembler.toDto(
      createOfferRequest,
      buyerUsername,
      validproductId
    );

    assertThat(createOfferDto.message).isEqualTo(createOfferRequest.message);
    assertThat(createOfferDto.amount.getValue()).isEqualTo(createOfferRequest.amount);
    assertThat(createOfferDto.productId).isEqualTo(validproductId);
    assertThat(createOfferDto.buyerUserName).isEqualTo(buyerUsername);
  }

  @Test
  void givenInvalidProductId_whenToDto_expectThrowsMissingParameterException() {
    createOfferRequest.message = validMessage;
    createOfferRequest.amount = validAmount;

    assertThrows(
      InvalidParameterException.class,
      () -> offerAssembler.toDto(createOfferRequest, buyerUsername, invalidProductId)
    );
  }

  @Test
  void givenInvalidAmount_whenToDto_expectThrowsMissingParameterException() {
    createOfferRequest.message = validMessage;
    createOfferRequest.amount = invalidAmount;

    assertThrows(
      InvalidParameterException.class,
      () -> offerAssembler.toDto(createOfferRequest, buyerUsername, validproductId)
    );
  }

  @Test
  void givenInvalidMessage_whenToDto_expectThrowsMissingParameterException() {
    createOfferRequest.message = invalidMessage;
    createOfferRequest.amount = validAmount;

    assertThrows(
      MissingParameterException.class,
      () -> offerAssembler.toDto(createOfferRequest, buyerUsername, validproductId)
    );
  }
}
