package ulaval.glo2003.product.domain;

import ulaval.glo2003.app.domain.Amount;

import ulaval.glo2003.app.domain.DateTime;

import java.util.UUID;

public class Offer {
    private String message;
    private Amount amount;
    private final UUID productId;
    private final String buyerUserName;
    private final DateTime createdAt;

    public Offer(String message, Amount amount, UUID productId, String buyerUserName, DateTime createdAt) {
        this.amount = amount;
        this.message = message;
        this.productId = productId;
        this.buyerUserName = buyerUserName;
        this.createdAt = createdAt;
    }

    public String getMessage() {
        return message;
    }

    public UUID getProductId() {
        return productId;
    }

    public DateTime getCreatedAt() {
        return createdAt;
    }

    public String getBuyerUserName() {
        return buyerUserName;
    }

    public Amount getAmount() {
        return amount;
    }

    public void setAmount(Amount amount) {
        this.amount = amount;
    }

    public void setMessage(String message) {
        this.message = message;
    }


}

