package ulaval.glo2003.common.errors;

public class NotPermittedErrorResponse {
    private String code = "NOT_PERMITTED";
    private String message;

    public NotPermittedErrorResponse(String message) {
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
