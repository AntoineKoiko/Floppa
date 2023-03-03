package ulaval.glo2003.common;

import static com.google.common.truth.Truth.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import org.checkerframework.checker.units.qual.A;
import org.junit.jupiter.api.Test;

class AmountTest {

  private Amount someOtherAmount = new Amount(5);

  @Test
  void givenLesserAmount_greaterThanReturnsTrue() {
    Amount someAmount = new Amount(6);

    assertThat(someAmount.greaterThan(someOtherAmount)).isTrue();
  }

  @Test
  void givenGreaterAmount_greaterThanReturnsFalse() {
    Amount someAmount = new Amount(4);

    assertThat(someAmount.greaterThan(someOtherAmount)).isFalse();
  }

  @Test
  void givenEqualAmount_greaterThanOrEqReturnsTrue() {
    Amount someAmount = new Amount(5);

    assertThat(someAmount.greaterThanOrEq(someOtherAmount)).isTrue();
  }

  @Test
  void givenGreaterAmount_greaterThanOfEqReturnsFalse() {
    Amount someAmount = new Amount(4);

    assertThat(someAmount.greaterThanOrEq(someOtherAmount)).isFalse();
  }
}
