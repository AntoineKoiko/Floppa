package ulaval.glo2003.product.domain;

import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import java.util.List;

public enum SaleStatus {
  ongoing,
  sold;

  public static boolean isSaleStatus(String saleStatus) {
    List<String> statusList = Arrays.asList("ongoing", "sold");

    return statusList.contains(saleStatus);
  }

  public static SaleStatus getSaleStatusFromString(String status)
    throws InvalidAlgorithmParameterException {
    switch (status) {
      case "ongoing":
        return SaleStatus.ongoing;
      case "sold":
        return SaleStatus.sold;
      default:
        throw new InvalidAlgorithmParameterException("Unknown sale status");
    }
  }
}
