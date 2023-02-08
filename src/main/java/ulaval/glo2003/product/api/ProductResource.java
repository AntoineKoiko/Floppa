package ulaval.glo2003.product.api;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.UUID;

import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.MissingParameterException;
import ulaval.glo2003.product.domain.ProductDto;
import ulaval.glo2003.product.service.ProductService;

@Path("/products")
public class ProductResource {

    private final ProductAssembler productAssembler;
    private final ProductService productService;

    public ProductResource(
            ProductAssembler productAssembler,
            ProductService productService
    ) {
        this.productAssembler = productAssembler;
        this.productService = productService;
    }

    @POST()
    @Consumes(MediaType.APPLICATION_JSON)
    @Path("/")
    public Response saveProduct(
            ProductRequest productRequest,
            @HeaderParam("X-Seller-Id") UUID sellerId
    )
            throws InvalidParameterException, ItemNotFoundException, MissingParameterException {
        ProductDto productDto = productAssembler.toDto(productRequest, sellerId);
        UUID productId = productService.saveProduct(productDto);
        String productLocation = String.format("products/%s", productId.toString());
        return Response
                .status(Response.Status.CREATED)
                .header("Location", productLocation)
                .build();
    }
}
