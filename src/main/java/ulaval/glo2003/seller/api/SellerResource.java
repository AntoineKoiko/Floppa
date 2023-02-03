package ulaval.glo2003.seller.api;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ulaval.glo2003.product.domain.Product;
import ulaval.glo2003.product.domain.ProductDto;
import ulaval.glo2003.product.domain.ProductRepository;
import ulaval.glo2003.product.infra.ProductRepositoryInMemoryImpl;
import ulaval.glo2003.seller.domain.FetchSellerDto;
import ulaval.glo2003.seller.domain.Seller;
import ulaval.glo2003.seller.domain.SellerDtoMapper;
import ulaval.glo2003.seller.domain.SellerRepository;
import ulaval.glo2003.seller.infra.SellerRepositoryInMemoryImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Path("/sellers")
public class SellerResource {
    SellerRepository sellerRepository;
    ProductRepository productRepository;
    SellerDtoMapper sellerDtoMapper;
    public SellerResource() {
        sellerRepository = new SellerRepositoryInMemoryImpl(new ArrayList<>());
        productRepository = new ProductRepositoryInMemoryImpl(new ArrayList<>());
        sellerDtoMapper = new SellerDtoMapper();
    }
    @POST
    @Path("/")
    public Response registerSeller() {
        return Response.ok().build();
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
