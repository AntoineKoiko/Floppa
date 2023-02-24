package ulaval.glo2003.app.domain;

public class PhoneNumber {

  private static final String PHONE_NUMBER_PATTERN = "\\d{11}";
  private String phoneNumberString;

  public PhoneNumber(String number) {
    this.phoneNumberString = number;
  }

  public String getPhoneNumberString() {
    return phoneNumberString;
  }

  public void setPhoneNumberString(String phoneNumberString) {
    this.phoneNumberString = phoneNumberString;
  }

  public boolean isValid() {
    return phoneNumberString.matches(PHONE_NUMBER_PATTERN);
  }

  @Override
  public String toString() {
    return phoneNumberString;
  }
}
