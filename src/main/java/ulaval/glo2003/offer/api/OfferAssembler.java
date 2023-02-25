package ulaval.glo2003.offer.api;

import java.util.UUID;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.common.FieldValidationUtil;
import ulaval.glo2003.product.api.CreateOfferRequest;
import ulaval.glo2003.product.domain.CreateOfferDto;

public class OfferAssembler {

  public CreateOfferDto toDto(
    CreateOfferRequest request,
    String buyerUserName,
    UUID productId
  ) throws InvalidParameterException {
    String verifiedMessage = FieldValidationUtil.validateNotEmptyNotNullString(
      request.message
    );
    FieldValidationUtil.validateNotNull(request.amount, "amount");
    FieldValidationUtil.validateNotNull(productId, "productId");
    String verifiedBuyerUserName = FieldValidationUtil.validateNotEmptyNotNullString(
      buyerUserName
    );

    return new CreateOfferDto(
      verifiedMessage,
      new Amount((request.amount.doubleValue())),
      productId,
      verifiedBuyerUserName
    );
  }
}
