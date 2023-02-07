package ulaval.glo2003.common.errors;

public class ItemNotFoundErrorResponse {
    private final String code = "ITEM_NOT_FOUND";
    private final String message;

    public ItemNotFoundErrorResponse(String message) {
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
