package ulaval.glo2003.app.exceptions;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;

public class NotPermittedExceptionMapper
  implements ExceptionMapper<NotPermittedException> {

  @Override
  public Response toResponse(NotPermittedException e) {
    NotPermittedException notPermittedException = new NotPermittedException(
      e.getMessage()
    );

    return Response.status(400).entity(notPermittedException).build();
  }
}
