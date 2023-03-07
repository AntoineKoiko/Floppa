package ulaval.glo2003.common;

import static com.google.common.truth.Truth.assertThat;

import org.junit.jupiter.api.Test;

class AmountTest {

  private Amount fiveAmount = new Amount(5);

  @Test
  void givenLesserAmount_greaterThanReturnsTrue() {
    Amount sixAmount = new Amount(6);

    assertThat(sixAmount.greaterThan(fiveAmount)).isTrue();
  }

  @Test
  void givenGreaterAmount_greaterThanReturnsFalse() {
    Amount fourAmount = new Amount(4);

    assertThat(fourAmount.greaterThan(fiveAmount)).isFalse();
  }

  @Test
  void givenEqualAmount_greaterThanOrEqReturnsTrue() {
    Amount anotherFiveAmount = new Amount(5);

    assertThat(anotherFiveAmount.greaterThanOrEq(fiveAmount)).isTrue();
  }

  @Test
  void givenLesserAmount_greaterThanOrEqReturnsTrue() {
    Amount sixAmount = new Amount(6);

    assertThat(sixAmount.greaterThanOrEq(fiveAmount)).isTrue();
  }

  @Test
  void givenGreaterAmount_greaterThanOfEqReturnsFalse() {
    Amount fourAmount = new Amount(4);

    assertThat(fourAmount.greaterThanOrEq(fiveAmount)).isFalse();
  }
}
