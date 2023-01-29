package ulaval.glo2003.seller.domain;

import java.util.List;
import java.util.UUID;

public interface SellerRepository {
    void save(Seller seller);

    List<Seller> fetchAll();
}
