package ulaval.glo2003.common.errors;

public class InvalidParameterErrorResponse {
    private String code = "INVALID_PARAMETER";
    private String message;

    public InvalidParameterErrorResponse(String message) {
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
