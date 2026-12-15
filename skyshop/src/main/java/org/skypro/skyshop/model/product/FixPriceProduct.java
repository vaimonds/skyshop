package org.skypro.skyshop.model.product;

import java.util.UUID;

public class FixPriceProduct extends  Product {
    private static final int  FIX_PRICE = 200;

    public FixPriceProduct(UUID id, String productName, int productPrice) {
        super(productName, id);
    }

    @Override
    public int getProductPrice() {
        return FIX_PRICE;
    }

    @Override
    public String toString() {
        return super.getProductName() + " с фиксированной ценой: " + "Фиксированная цена <" + getProductPrice() + ">" ;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }
}
