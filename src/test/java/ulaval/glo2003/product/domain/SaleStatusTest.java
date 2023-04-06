package ulaval.glo2003.product.domain;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;

import java.security.InvalidAlgorithmParameterException;
import org.junit.jupiter.api.Test;

class SaleStatusTest {

  @Test
  public void givenValidSaleStatus_shouldReturnTrue() {
    assertTrue(SaleStatus.isSaleStatus("ongoing"));
    assertTrue(SaleStatus.isSaleStatus("sold"));
  }

  @Test
  public void givenInvalidSaleStatus_shouldReturnFalse() {
    assertFalse(SaleStatus.isSaleStatus("invalid"));
  }

  @Test
  public void givenEmptySaleStatus_shouldReturnFalse() {
    assertFalse(SaleStatus.isSaleStatus(""));
  }

  @Test
  public void givenOngoingSaleStatus_shouldReturnOngoingSaleStatus()
    throws InvalidAlgorithmParameterException {
    assertEquals(SaleStatus.ongoing, SaleStatus.getSaleStatusFromString("ongoing"));
  }

  @Test
  public void givenSoldSaleStatus_shouldReturnSoldSaleStatus()
    throws InvalidAlgorithmParameterException {
    assertEquals(SaleStatus.sold, SaleStatus.getSaleStatusFromString("sold"));
  }

  @Test
  void givenInvalidSaleStatus_shouldThrowInvalidAlgorithmParameterException() {
    assertThrows(
      InvalidAlgorithmParameterException.class,
      () -> SaleStatus.getSaleStatusFromString("invalid")
    );
  }
}
