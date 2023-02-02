package ulaval.glo2003.seller.api;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.seller.domain.RegisterSellerDto;
import ulaval.glo2003.seller.domain.Seller;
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
  public Response fetchAllSeller() {
    List<Seller> sellers = sellerService.fetchAllSellers();
    return Response.ok(sellerAssembler.toResponse(sellers)).build();
  }

  @POST
  @Consumes(MediaType.APPLICATION_JSON)
  @Path("/")
  public Response registerSeller(RegisterSellerRequest registerSellerRequest)
    throws InvalidParameterException {
    RegisterSellerDto registerSellerDto = sellerAssembler.toDto(registerSellerRequest);
    sellerService.registerSeller(registerSellerDto);
    return Response.status(Response.Status.CREATED).build();
  }

  @GET
  @Path("/{sellerId}")
  public Response fetchSeller() {
    return Response.ok().build();
  }
}
