package ulaval.glo2003.seller.api;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.product.domain.ProductDto;
import ulaval.glo2003.product.domain.ProductRepository;
import ulaval.glo2003.product.infra.ProductRepositoryInMemoryImpl;
import ulaval.glo2003.seller.domain.*;
import ulaval.glo2003.seller.infra.SellerRepositoryInMemoryImpl;
import ulaval.glo2003.seller.service.SellerService;

@Path("/sellers")
public class SellerResource {

  private final SellerAssembler sellerAssembler;
  private final SellerService sellerService;

  private final SellerRepository sellerRepository;
  private final ProductRepository productRepository;
  private final SellerDtoMapper sellerDtoMapper;

  public SellerResource(SellerAssembler sellerAssembler, SellerService sellerService) {
    this.sellerAssembler = sellerAssembler;
    this.sellerService = sellerService;

    sellerRepository = new SellerRepositoryInMemoryImpl(new ArrayList<>());
    productRepository = new ProductRepositoryInMemoryImpl(new ArrayList<>());
    sellerDtoMapper = new SellerDtoMapper();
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
  @Produces(MediaType.APPLICATION_JSON)
  public Response fetchSeller(@PathParam("sellerId") UUID sellerId) {
    Seller seller = sellerRepository.findById(sellerId);
    List<ProductDto> sellersProducts = productRepository.findBySeller(sellerId);
    FetchSellerDto sellerDto = sellerDtoMapper.toDto(seller, sellersProducts);

    return Response.ok(200).entity(sellerDto).build();
  }
}
