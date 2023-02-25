package ulaval.glo2003.product.service;

import ulaval.glo2003.product.domain.CreateOfferDto;
import ulaval.glo2003.product.domain.Offer;
import ulaval.glo2003.product.domain.OfferFactory;
import ulaval.glo2003.product.domain.ProductRepository;

public class OfferService {
    private final ProductRepository productRepository;
    private final OfferFactory offerFactory;

    public OfferService(ProductRepository productRepository, OfferFactory offerFactory) {
        this.productRepository = productRepository;
        this.offerFactory = offerFactory;
    }

    public void saveOffer(CreateOfferDto createOfferDto) {
        Offer offer = offerFactory.CreateOffer(createOfferDto);
        productRepository.save(offer);
    }
}
