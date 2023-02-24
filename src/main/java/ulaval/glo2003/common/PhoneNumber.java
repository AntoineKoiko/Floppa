package ulaval.glo2003.common;

public class PhoneNumber {

  private static final String PHONE_NUMBER_PATTERN = "\\d{11}";
  private final String phoneNumberString;

  public PhoneNumber(String number) {
    this.phoneNumberString = number;
  }

  @Override
  public String toString() {
    return phoneNumberString;
  }

  public boolean isValid() {
    return phoneNumberString.matches(PHONE_NUMBER_PATTERN);
  }
}
