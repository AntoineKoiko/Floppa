package ulaval.glo2003.app.exceptions;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import ulaval.glo2003.common.errors.ItemNotFoundErrorResponse;

public class ItemNotFoundExceptionMapper
  implements ExceptionMapper<ItemNotFoundException> {

  @Override
  public Response toResponse(ItemNotFoundException e) {
    ItemNotFoundErrorResponse itemNotFoundErrorResponse = new ItemNotFoundErrorResponse(
      e.getMessage()
    );
    return Response
      .status(404)
      .type(MediaType.APPLICATION_JSON)
      .entity(itemNotFoundErrorResponse)
      .build();
  }
}
