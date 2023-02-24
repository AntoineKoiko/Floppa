package ulaval.glo2003.app.domain;

public class Email {

  private static final String EMAIL_PATTERN =
    "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{1,7}$";
  private String emailString;

  public Email(String email) {
    this.emailString = email;
  }

  public String getEmail() {
    return emailString;
  }

  public boolean isValid() {
    return emailString.matches(EMAIL_PATTERN);
  }

  @Override
  public String toString() {
    return emailString;
  }
}
