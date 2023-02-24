package ulaval.glo2003.app.domain;

public class Amount {

  private double dollar;

  public Amount(double dollar) {
    this.dollar = dollar;
  }

  public double getValue() {
    return dollar;
  }

  public boolean greaterThan(Amount otherAmount) {
    return this.dollar > otherAmount.getValue();
  }

  public boolean greaterThanOrEq(Amount otherAmount) {
    return this.dollar >= otherAmount.getValue();
  }

  public void setDollar(double Amount) {
    this.dollar = Amount;
  }
}
