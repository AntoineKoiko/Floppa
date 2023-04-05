package ulaval.glo2003.seller.api;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.common.FieldValidationUtil;
import ulaval.glo2003.seller.domain.*;
import ulaval.glo2003.seller.service.SellerService;

@Path("/sellers")
public class SellerResource {

  private final SellerAssembler sellerAssembler;
  private final SellerService sellerService;

  public SellerResource(SellerAssembler sellerAssembler, SellerService sellerService) {
    this.sellerAssembler = sellerAssembler;
    this.sellerService = sellerService;
  }

  @GET
  @Produces(MediaType.APPLICATION_JSON)
  @Path("/")
  public Response fetchAllSellers() throws ItemNotFoundException {
    List<Seller> sellers = sellerService.fetchAllSellers();
    return Response.ok(sellerAssembler.toResponse(sellers)).build();
  }

  @POST
  @Consumes(MediaType.APPLICATION_JSON)
  @Path("/")
  public Response registerSeller(RegisterSellerRequest registerSellerRequest)
    throws InvalidParameterException, MissingParameterException {
    RegisterSellerDto registerSellerDto = sellerAssembler.toDto(registerSellerRequest);
    UUID sellerId = sellerService.registerSeller(registerSellerDto);
    String sellerLocation = String.format("sellers/%s", sellerId.toString());
    return Response
      .status(Response.Status.CREATED)
      .header("Location", sellerLocation)
      .build();
  }

  @GET
  @Path("/{sellerId}")
  @Produces(MediaType.APPLICATION_JSON)
  public Response fetchSeller(@PathParam("sellerId") String pathSellerId)
    throws ItemNotFoundException {
    if (!FieldValidationUtil.validateUUID(pathSellerId)) {
      throw new ItemNotFoundException("Unknown seller");
    }
    UUID sellerId = UUID.fromString(pathSellerId);
    FetchSellerResponseDto fetchSellerResponseDto = sellerService.fetchSeller(sellerId);
    return Response.ok(200).entity(fetchSellerResponseDto).build();
  }
}
