package ulaval.glo2003.seller.infra;

import ulaval.glo2003.seller.domain.Seller;
import ulaval.glo2003.seller.domain.SellerRepository;

import java.util.ArrayList;
import java.util.UUID;
import java.util.List;

public class SellerRepositoryImplInMemory implements SellerRepository {
    private final List<Seller> sellers = new ArrayList<>();

    public SellerRepositoryImplInMemory() {
    }

    @Override
    public void save(Seller seller) {
        this.sellers.add(seller);
    }

    @Override
    public List<Seller> fetchAll() {
        return sellers;
    }
}
