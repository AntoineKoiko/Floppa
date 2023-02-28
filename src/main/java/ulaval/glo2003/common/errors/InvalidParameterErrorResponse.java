package ulaval.glo2003.common.errors;

public class InvalidParameterErrorResponse {

  private String code = "INVALID_PARAMETER";
  private String description;

  public InvalidParameterErrorResponse(String message) {
    this.description = message;
  }

  public String getCode() {
    return code;
  }

  public String getDescription() {
    return description;
  }
}
