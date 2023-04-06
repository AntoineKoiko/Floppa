package ulaval.glo2003.product.api;

import static com.google.common.truth.Truth.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.product.api.CreateOfferRequest;
import ulaval.glo2003.product.api.OfferAssembler;
import ulaval.glo2003.product.domain.CreateOfferDto;

class OfferAssemblerTest {

  private OfferAssembler offerAssembler;
  private CreateOfferRequest createOfferRequest;
  private String buyerUsername = "Joe";
  private UUID validproductId = UUID.randomUUID();
  private UUID missingProductId = null;
  private String invalidMessage = "";
  private Number validAmount = 2;
  private Number missingAmount = null;

  @BeforeEach
  void setUp() {
    offerAssembler = new OfferAssembler();
    createOfferRequest = new CreateOfferRequest();
  }

  @Test
  void givenValidInformation_whenToDto_expectCreateOfferDto()
    throws InvalidParameterException, MissingParameterException, ItemNotFoundException {
    createOfferRequest.message = "A message";
    createOfferRequest.amount = validAmount;

    CreateOfferDto createOfferDto = offerAssembler.toDto(
      createOfferRequest,
      buyerUsername,
      validproductId.toString()
    );

    assertThat(createOfferDto.message).isEqualTo(createOfferRequest.message);
    assertThat(createOfferDto.amount.getValue()).isEqualTo(createOfferRequest.amount);
    assertThat(createOfferDto.productId).isEqualTo(validproductId);
    assertThat(createOfferDto.buyerUserName).isEqualTo(buyerUsername);
  }

  @Test
  void givenMissingProductId_whenToDto_expectThrowsMissingParameterException() {
    createOfferRequest.message = "A message";
    createOfferRequest.amount = validAmount;

    assertThrows(
      MissingParameterException.class,
      () -> offerAssembler.toDto(createOfferRequest, buyerUsername, null)
    );
  }

  @Test
  void givenMissingAmount_whenToDto_expectThrowsMissingParameterException() {
    createOfferRequest.message = "A message";
    createOfferRequest.amount = missingAmount;

    assertThrows(
      MissingParameterException.class,
      () ->
        offerAssembler.toDto(createOfferRequest, buyerUsername, validproductId.toString())
    );
  }

  @Test
  void givenMissingMessage_whenToDto_expectThrowsInvalidParameterException() {
    createOfferRequest.message = null;
    createOfferRequest.amount = validAmount;

    assertThrows(
      MissingParameterException.class,
      () ->
        offerAssembler.toDto(createOfferRequest, buyerUsername, validproductId.toString())
    );
  }
}
