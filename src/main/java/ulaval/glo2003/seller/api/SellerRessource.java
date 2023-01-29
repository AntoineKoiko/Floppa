package ulaval.glo2003.seller.api;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ulaval.glo2003.seller.domain.RegisterSellerDto;
import ulaval.glo2003.seller.domain.Seller;
import ulaval.glo2003.seller.service.SellerService;

import java.util.ArrayList;
import java.util.List;

@Path("sellers")
public class SellerRessource {
    private final SellerAssembler sellerAssembler;
    private final SellerService sellerService;

    public SellerRessource(SellerAssembler sellerAssembler, SellerService sellerService) {
        this.sellerAssembler = sellerAssembler;
        this.sellerService = sellerService;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/")
    public Response fetchAllSellers() {
        List<Seller> sellers = sellerService.fetchAllSellers();
        SellerListResponseDto sellersResponseDto = sellerAssembler.toSellerListResponseDto(sellers);
        return Response.ok(sellersResponseDto).build();
    }

   @POST
    @Path("/")
    @Produces(MediaType.APPLICATION_JSON)
    public Response registerSeller(RegisterSellerRequest registerSellerRequest) {
        RegisterSellerDto registerSellerDto = this.sellerAssembler.toDto(registerSellerRequest);
        sellerService.registerSeller(registerSellerDto);
        return Response.status(Response.Status.CREATED).build();
    }
}
