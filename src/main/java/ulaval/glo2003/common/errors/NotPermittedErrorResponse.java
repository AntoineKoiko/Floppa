package ulaval.glo2003.common.errors;

public class NotPermittedErrorResponse {

  private String code = "NOT_PERMITTED";
  private String description;

  public NotPermittedErrorResponse(String message) {
    this.description = message;
  }

  public String getCode() {
    return code;
  }

  public String getDescription() {
    return description;
  }
}
