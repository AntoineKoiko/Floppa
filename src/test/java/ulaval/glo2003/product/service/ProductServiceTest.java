package ulaval.glo2003.product.service;


import org.junit.Assert;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ulaval.glo2003.app.exceptions.InvalidParameterException;
import ulaval.glo2003.app.exceptions.ItemNotFoundException;
import ulaval.glo2003.app.exceptions.NotPermittedException;
import ulaval.glo2003.common.Amount;
import ulaval.glo2003.common.Email;
import ulaval.glo2003.common.PhoneNumber;
import ulaval.glo2003.offer.domain.Offer;
import ulaval.glo2003.offer.service.OfferService;
import ulaval.glo2003.product.domain.*;
import ulaval.glo2003.seller.domain.Seller;
import ulaval.glo2003.seller.domain.SellerRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    private UUID productId = UUID.randomUUID();

    private UUID sellerId = UUID.randomUUID();

    private ProductDto productDto = new ProductDto("Pink hairbrush", "Pink and all.", new Amount(15.69), ProductCategory.BEAUTY, sellerId);

    private Product product = new Product(productId, productDto.title, productDto.description, new Amount(15.69), ProductCategory.BEAUTY, LocalDateTime.now(), sellerId);

    private Seller seller = new Seller(productDto.sellerId, "John Doe", LocalDate.now().minusYears(21), new Email("test@mail.ca"),
            new PhoneNumber("01112223333"),
            "A bio",
            LocalDateTime.now());

    private List<Offer> offers = new ArrayList<>();

    @Mock
    private ProductFactory productFactory;

    @Mock
    private SellerRepository sellerRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductDtoMapper productDtoMapper;

    @Mock
    private OfferService offerService;

    @Mock
    private Product productMock;


    @InjectMocks
    private ProductService productService;

    @Test
    void givenProductDtoAssertThatProductServiceSaveProduct() throws ItemNotFoundException {
        when(productFactory.createProduct(productDto)).thenReturn(product);
        productService.saveProduct(productDto);
        verify(productRepository, times(1)).save(product);
    }

    @Test
    void givenProductIdAssertThatProductServiceSearchProductSellerAndOffers() throws ItemNotFoundException {
        when(productRepository.findById(productId)).thenReturn(productMock);
        when(productMock.getSellerId()).thenReturn(sellerId);
        when(sellerRepository.findById(productDto.sellerId)).thenReturn(seller);
        when(offerService.getProductOffers(productId)).thenReturn(offers);

        productService.fetchProduct(product.getId());

        verify(productRepository, times(1)).findById(product.getId());
        verify(sellerRepository, times(1)).findById(productDto.sellerId);
        verify(offerService, times(1)).getProductOffers(product.getId());
        verify(productMock, times(1)).setOffers(offers);
    }

    @Test
    void givenfilterFetchAllProductReturnListProductDto() throws ItemNotFoundException {
        Optional<UUID> optionalSellerId = Optional.of(sellerId);
        SearchProductFilterDto filters = new SearchProductFilterDto(optionalSellerId, Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty());
        List<Product> products = new ArrayList<>();
        products.add(product);
        products.add(product);
        when(productRepository.findWithFilters(filters)).thenReturn(products);

        productService.fetchAllProducts(filters);

        verify(productRepository, times(1)).findWithFilters(filters);
        verify(sellerRepository, times(products.size())).findById(sellerId);

    }

    @Test
    void givenValidCreateOfferDtoaddOfferToProductSetOfferisCall() throws ItemNotFoundException, InvalidParameterException, NotPermittedException {
        Amount amount = new Amount(33.33);
        String username = "buyerUserName";
        String message = "Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor! ";
        CreateOfferDto createOfferDto = new CreateOfferDto(message, amount, productId, username);
        List<Offer> offers = new ArrayList<>();
        when(productRepository.findById(productId)).thenReturn(productMock);
        when(offerService.getProductOffers(productId)).thenReturn(offers);
        when(productMock.hasOfferWithUsername("buyerUserName")).thenReturn(false);
        when(productMock.isPriceAcceptable(amount)).thenReturn(true);

        productService.addOfferToProduct(createOfferDto);

        verify(productRepository, times(1)).findById(productId);
        verify(offerService, times(1)).getProductOffers(productId);
        verify(productMock, times(1)).setOffers(offers);
        verify(offerService, times(1)).createOffer(createOfferDto);
    }

    @Test
    void givenInvalidMessageInCreateOfferDtoThrowInvalidParameterException() throws ItemNotFoundException {
        Amount amount = new Amount(33.33);
        String username = "buyerUserName";
        String message = "Hodor!";
        CreateOfferDto createOfferDto = new CreateOfferDto(message, amount, productId, username);
        List<Offer> offers = new ArrayList<>();
        when(productRepository.findById(productId)).thenReturn(productMock);
        when(offerService.getProductOffers(productId)).thenReturn(offers);
        when(productMock.hasOfferWithUsername("buyerUserName")).thenReturn(false);
        when(productMock.isPriceAcceptable(amount)).thenReturn(true);

        Assert.assertThrows(InvalidParameterException.class, () -> productService.addOfferToProduct(createOfferDto));
    }

    @Test
    void givenOfferAlreadyMadeByUserNameInCreateOfferDtoThrowNotPermittedException() throws ItemNotFoundException {
        Amount amount = new Amount(33.33);
        String username = "buyerUserName";
        String message = "Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor! ";
        CreateOfferDto createOfferDto = new CreateOfferDto(message, amount, productId, username);
        List<Offer> offers = new ArrayList<>();
        when(productRepository.findById(productId)).thenReturn(productMock);
        when(offerService.getProductOffers(productId)).thenReturn(offers);
        when(productMock.hasOfferWithUsername("buyerUserName")).thenReturn(true);


        Assert.assertThrows(NotPermittedException.class, () -> productService.addOfferToProduct(createOfferDto));
    }

    @Test
    void givenOfferWithUnacceptablePriceCreateOfferDtoThrownInvalidParameterException() throws ItemNotFoundException {
        Amount amount = new Amount(33.33);
        String username = "buyerUserName";
        String message = "Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor!Hodor! ";
        CreateOfferDto createOfferDto = new CreateOfferDto(message, amount, productId, username);
        List<Offer> offers = new ArrayList<>();
        when(productRepository.findById(productId)).thenReturn(productMock);
        when(offerService.getProductOffers(productId)).thenReturn(offers);
        when(productMock.hasOfferWithUsername("buyerUserName")).thenReturn(false);
        when(productMock.isPriceAcceptable(amount)).thenReturn(false);
        when(productMock.getSuggestedPrice()).thenReturn(amount);

        Assert.assertThrows(InvalidParameterException.class, () -> productService.addOfferToProduct(createOfferDto));
    }





}