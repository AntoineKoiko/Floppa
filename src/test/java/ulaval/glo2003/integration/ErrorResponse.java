package ulaval.glo2003.integration;

public class ErrorResponse {

  public String code;
  public String description;

  public ErrorResponse() {}

  public ErrorResponse(String code, String description) {
    this.code = code;
    this.description = description;
  }
}
