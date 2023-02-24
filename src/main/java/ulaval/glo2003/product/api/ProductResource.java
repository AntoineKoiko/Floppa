package ulaval.glo2003.product.api;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Optional;
import java.util.UUID;
import java.util.UUID;
import ulaval.glo2003.app.domain.Amount;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.product.domain.CreateOfferDto;
import ulaval.glo2003.product.domain.ProductDto;
import ulaval.glo2003.product.domain.SearchProductFilterDto;
import ulaval.glo2003.product.service.ProductService;

@Path("/products")
public class ProductResource {

  private final OfferAssembler offerAssembler;
  private final ProductAssembler productAssembler;
  private final ProductService productService;

  public ProductResource(
    OfferAssembler offerAssembler,
    ProductAssembler productAssembler,
    ProductService productService
  ) {
    this.offerAssembler = offerAssembler;
    this.productAssembler = productAssembler;
    this.productService = productService;
  }

  @POST
  @Consumes(MediaType.APPLICATION_JSON)
  @Path("/")
  public Response saveProduct(
    ProductRequest productRequest,
    @HeaderParam("X-Seller-Id") UUID sellerId
  ) throws InvalidParameterException, ItemNotFoundException, MissingParameterException {
    ProductDto productDto = productAssembler.toDto(productRequest, sellerId);
    UUID productId = productService.saveProduct(productDto);
    String productLocation = String.format("products/%s", productId.toString());
    return Response
      .status(Response.Status.CREATED)
      .header("Location", productLocation)
      .build();
  }

  @POST
  @Consumes(MediaType.APPLICATION_JSON)
  @Path("/{productId}/offers")
  public Response createOffer(
    CreateOfferRequest createOfferRequest,
    @PathParam("productId") UUID productId,
    @HeaderParam("X-Buyer-Username") String buyerUsername
  ) throws InvalidParameterException {
    offerAssembler.toDto(createOfferRequest, buyerUsername, productId);
    return Response.status(Response.Status.CREATED).build();
  }

  @GET
  @Produces(MediaType.APPLICATION_JSON)
  @Path("/")
  public Response getProducts(
    @QueryParam("sellerId") Optional<UUID> sellerId,
    @QueryParam("title") Optional<String> title,
    @QueryParam("category") Optional<String> category,
    @QueryParam("minimumPrice") Optional<String> minPrice,
    @QueryParam("maximumPrice") Optional<String> maxPrice
  ) throws InvalidParameterException, MissingParameterException {
    SearchProductFilterDto searchProductFilterDto = productAssembler.toDto(
      sellerId,
      title,
      category,
      minPrice,
      maxPrice
    );
    return Response.status(Response.Status.OK).build();
  }
}
