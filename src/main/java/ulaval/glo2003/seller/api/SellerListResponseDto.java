package ulaval.glo2003.seller.api;

import ulaval.glo2003.seller.domain.Seller;

import java.util.List;

public class SellerListResponseDto {
    public final List<Seller> sellers;

    public SellerListResponseDto(List<Seller> sellers) {
        this.sellers = sellers;
    }
}
