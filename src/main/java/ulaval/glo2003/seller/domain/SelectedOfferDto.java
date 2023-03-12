package ulaval.glo2003.seller.domain;

import java.util.Optional;
import ulaval.glo2003.common.Amount;

public class SelectedOfferDto {

  public final String username;
  public final double amount;

  public SelectedOfferDto(String username, Amount amount) {
    this.username = username;
    this.amount = amount.getValue();
  }
}
