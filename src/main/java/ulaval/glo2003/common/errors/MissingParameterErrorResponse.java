package ulaval.glo2003.common.errors;

public class MissingParameterErrorResponse {

  private String code = "MISSING_PARAMETER";
  private String description;

  public MissingParameterErrorResponse(String message) {
    this.description = message;
  }

  public String getCode() {
    return code;
  }

  public String getDescription() {
    return description;
  }
}
