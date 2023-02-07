package ulaval.glo2003.common.errors;

public class MissingParameterErrorResponse {
    private String code = "MISSING_PARAMETER";
    private String message;

    public MissingParameterErrorResponse(String message) {
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
