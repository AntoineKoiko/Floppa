package ulaval.glo2003.common.errors;

public class ItemNotFoundErrorResponse {

  private final String code = "ITEM_NOT_FOUND";
  private final String description;

  public ItemNotFoundErrorResponse(String message) {
    this.description = message;
  }

  public String getCode() {
    return code;
  }

  public String getDescription() {
    return description;
  }
}
