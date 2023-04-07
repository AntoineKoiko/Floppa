package ulaval.glo2003.app.exceptions;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import ulaval.glo2003.common.errors.NotPermittedErrorResponse;

public class NotPermittedExceptionMapper
  implements ExceptionMapper<NotPermittedException> {

  @Override
  public Response toResponse(NotPermittedException e) {
    NotPermittedErrorResponse notPermittedErrorResponse = new NotPermittedErrorResponse(
      e.getMessage()
    );

    return Response
      .status(400)
      .type(MediaType.APPLICATION_JSON)
      .entity(notPermittedErrorResponse)
      .build();
  }
}
