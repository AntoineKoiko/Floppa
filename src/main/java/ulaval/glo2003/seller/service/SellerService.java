package ulaval.glo2003.seller.service;

import ulaval.glo2003.seller.domain.RegisterSellerDto;
import ulaval.glo2003.seller.domain.Seller;
import ulaval.glo2003.seller.domain.SellerFactory;
import ulaval.glo2003.seller.domain.SellerRepository;

import java.util.List;

public class SellerService {
    private final SellerRepository sellerRepository;
    private final SellerFactory sellerFactory;

    public SellerService(SellerRepository sellerRepository, SellerFactory sellerFactory) {
        this.sellerRepository = sellerRepository;
        this.sellerFactory = sellerFactory;
    }

    public void registerSeller(RegisterSellerDto registerSellerDto) {
        Seller seller = sellerFactory.createSeller(
                registerSellerDto.getName(),
                registerSellerDto.getBirthdate(),
                registerSellerDto.getEmail(),
                registerSellerDto.getPhoneNumber(),
                registerSellerDto.getBio()
        );
        sellerRepository.save(seller);
    }

    public List<Seller> fetchAllSellers() {
        return sellerRepository.fetchAll();
    }
}
