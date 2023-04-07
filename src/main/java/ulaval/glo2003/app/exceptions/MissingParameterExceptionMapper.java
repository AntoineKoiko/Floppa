package ulaval.glo2003.app.exceptions;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import ulaval.glo2003.common.errors.MissingParameterErrorResponse;

public class MissingParameterExceptionMapper
  implements ExceptionMapper<MissingParameterException> {

  @Override
  public Response toResponse(MissingParameterException exception) {
    MissingParameterErrorResponse missingParameterErrorResponse = new MissingParameterErrorResponse(
      exception.getMessage()
    );

    return Response
      .status(400)
      .type(MediaType.APPLICATION_JSON)
      .entity(missingParameterErrorResponse)
      .build();
  }
}
