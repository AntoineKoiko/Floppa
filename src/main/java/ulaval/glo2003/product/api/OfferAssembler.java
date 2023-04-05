package ulaval.glo2003.product.api;

import java.util.UUID;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.common.FieldValidationUtil;
import ulaval.glo2003.product.api.CreateOfferRequest;
import ulaval.glo2003.product.domain.CreateOfferDto;

public class OfferAssembler {

  public CreateOfferDto toDto(
    CreateOfferRequest request,
    String buyerUserName,
    String productId
  ) throws InvalidParameterException, MissingParameterException, ItemNotFoundException {
    String verifiedMessage = FieldValidationUtil.validateNotEmptyNotNullString(
      request.message,
      "message"
    );
    FieldValidationUtil.validateNotNull(request.amount, "amount");
    FieldValidationUtil.validateNotNull(productId, "productId");

    if (!FieldValidationUtil.validateUUID(productId)) {
      throw new ItemNotFoundException("Product not found");
    }

    return new CreateOfferDto(
      verifiedMessage,
      new Amount((request.amount.doubleValue())),
      UUID.fromString(productId),
      buyerUserName
    );
  }
}
