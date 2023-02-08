package ulaval.glo2003.app.exceptions;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;

public class GlobalExceptionMapper implements ExceptionMapper<RuntimeException> {

    @Override
    public Response toResponse(RuntimeException exception) {
        exception.printStackTrace();
        return Response
                .status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("Internal error")
                .build();
    }
}
