package org.skypro.skyshop.model.product;

import java.util.UUID;

public class SimpleProduct extends  Product {
    private int productPrice;

    public SimpleProduct(UUID id, String productName, int productPrice) {
        super(productName, id);
        if (productPrice <= 0) {
            throw new IllegalArgumentException("Цена продукта не соответствует условию > 0");
        }
        this.productPrice = productPrice;
    }

    @Override
    public int getProductPrice() {
        return productPrice;
    }

    @Override
    public boolean isSpecial() {
        return false;
    }
}
