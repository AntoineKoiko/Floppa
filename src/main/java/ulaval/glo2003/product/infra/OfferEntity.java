package ulaval.glo2003.product.infra;

import dev.morphia.annotations.Entity;

@Entity
public class OfferEntity {
    private final String message;
    private final double amount;
    private final String productId;
    private final String buyerUserName;
    private final String selectedStatus;
    private final String createdAt;

    public OfferEntity(String message, double amount, String productId, String buyerUserName, String selectedStatus, String createdAt) {
        this.message = message;
        this.amount = amount;
        this.productId = productId;
        this.buyerUserName = buyerUserName;
        this.selectedStatus = selectedStatus;
        this.createdAt = createdAt;
    }

    public String getMessage() {
        return message;
    }

    public double getAmount() {
        return amount;
    }

    public String getProductId() {
        return productId;
    }

    public String getBuyerUserName() {
        return buyerUserName;
    }

    public String getSelectedStatus() {
        return selectedStatus;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}
