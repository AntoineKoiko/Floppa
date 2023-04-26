package ulaval.glo2003.buyer.api;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.buyer.api.BuyerOfferHistoryResponse;
import ulaval.glo2003.buyer.domain.OfferHistoryDto;
import ulaval.glo2003.product.api.ProductAssembler;
import ulaval.glo2003.product.domain.Product;
import ulaval.glo2003.product.service.ProductService;

@Path("/buyers")
public class BuyerResource {

  private final ProductAssembler productAssembler;
  private final ProductService productService;

  public BuyerResource(ProductAssembler productAssembler, ProductService productService) {
    this.productAssembler = productAssembler;
    this.productService = productService;
  }

  @GET
  @Produces(MediaType.APPLICATION_JSON)
  @Path("{username}")
  public Response getBuyerHistory(@PathParam("username") String username)
    throws ItemNotFoundException {
    List<Product> foundProducts = productService.getProductsByBuyer(username);
    List<String> sellersUsernames = productService.getSellersUsernames(foundProducts);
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
