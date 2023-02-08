package ulaval.glo2003.seller.domain;

import ulaval.glo2003.app.exceptions.ItemNotFoundException;

import java.util.List;
import java.util.UUID;

public interface SellerRepository {
    public void save(Seller seller);

    public List<Seller> fetchAll();

    public Seller findById(UUID id) throws ItemNotFoundException;
}
