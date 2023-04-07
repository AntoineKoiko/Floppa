package ulaval.glo2003.app.exceptions;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import ulaval.glo2003.common.errors.InvalidParameterErrorResponse;

public class InvalidParameterExceptionMapper
  implements ExceptionMapper<InvalidParameterException> {

  @Override
  public Response toResponse(InvalidParameterException exception) {
    InvalidParameterErrorResponse invalidParameterErrorResponse = new InvalidParameterErrorResponse(
      exception.getMessage()
    );
    return Response
      .status(400)
      .type(MediaType.APPLICATION_JSON)
      .entity(invalidParameterErrorResponse)
      .build();
  }
}
