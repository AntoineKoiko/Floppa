package ulaval.glo2003.product.api;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.app.exceptions.NotPermittedException;
import ulaval.glo2003.common.FieldValidationUtil;
import ulaval.glo2003.product.domain.*;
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
    @HeaderParam("X-Seller-Id") String sellerId
  ) throws InvalidParameterException, ItemNotFoundException, MissingParameterException {
    ProductDto productDto = productAssembler.sellProductRequestToDto(
      productRequest,
      sellerId
    );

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
    @PathParam("productId") String productId,
    @HeaderParam("X-Buyer-Username") String buyerUsername
  )
    throws InvalidParameterException, ItemNotFoundException, NotPermittedException, MissingParameterException {
    CreateOfferDto createOfferDto = offerAssembler.toDto(
      createOfferRequest,
      buyerUsername,
      productId
    );

    productService.addOfferToProduct(createOfferDto);

    return Response.status(Response.Status.CREATED).build();
  }

  @GET
  @Produces(MediaType.APPLICATION_JSON)
  @Path("/")
  public Response getProducts(
    @QueryParam("sellerId") Optional<String> sellerId,
    @QueryParam("title") Optional<String> title,
    @QueryParam("category") Optional<String> category,
    @QueryParam("minPrice") Optional<String> minPrice,
    @QueryParam("maxPrice") Optional<String> maxPrice
  ) throws InvalidParameterException, MissingParameterException, ItemNotFoundException {
    SearchProductFilterDto searchProductFilterDto = productAssembler.sellProductRequestToDto(
      sellerId,
      title,
      category,
      minPrice,
      maxPrice
    );

    ListProductsResponseDto products = productService.fetchAllProducts(
      searchProductFilterDto
    );

    return Response.status(Response.Status.OK).entity(products).build();
  }

  @GET
  @Produces(MediaType.APPLICATION_JSON)
  @Path("/{productId}")
  public Response getProduct(@PathParam("productId") String productId)
    throws ItemNotFoundException {
    if (!FieldValidationUtil.validateUUID(productId)) {
      throw new ItemNotFoundException("Unknown product");
    }
    GetProductResponseDto productResponse = productService.fetchProduct(
      UUID.fromString(productId)
    );

    return Response.status(Response.Status.OK).entity(productResponse).build();
  }

  @POST
  @Consumes(MediaType.APPLICATION_JSON)
  @Path("/{productId}/sell")
  public Response sellProduct(
    SellProductRequest sellProductRequest,
    @PathParam("productId") String pathProductId,
    @HeaderParam("X-Seller-Id") String xSellerId
  ) throws NotPermittedException, ItemNotFoundException, MissingParameterException {
    if (!FieldValidationUtil.validateUUID(pathProductId)) {
      throw new ItemNotFoundException("Unknown product");
    }
    if (!FieldValidationUtil.validateUUID(xSellerId)) {
      throw new ItemNotFoundException("Unknown seller");
    }
    UUID sellerId = UUID.fromString(xSellerId);
    UUID productId = UUID.fromString(pathProductId);
    SellProductDto sellProductDto = productAssembler.sellProductRequestToDto(
      sellProductRequest,
      productId,
      sellerId
    );
    productService.sellProduct(sellProductDto);

    return Response.status(Response.Status.OK).build();
  }

  @GET
  @Produces(MediaType.APPLICATION_JSON)
  @Path("buyers/{username}")
  public Response getBuyerHistory(@PathParam("username") String username)
    throws ItemNotFoundException {
    List<Product> foundProducts = productService.getBuyerProductsBids(username);
    List<String> sellersUsernames = productService.getSellerUsername(foundProducts);
    List<OfferHistoryDto> buyerOffersHistory = productAssembler.productToOfferHistoryDto(
      foundProducts,
      sellersUsernames,
      username
    );
    BuyerOfferHistoryResponse buyerOfferHistory = new BuyerOfferHistoryResponse(
      buyerOffersHistory
    );

    return Response.status(Response.Status.OK).entity(buyerOfferHistory).build();
  }
}
