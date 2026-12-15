package org.skypro.skyshop.model.basket;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.util.*;

@Component
@SessionScope
public class ProductBasket {
    private final Map<UUID, Integer> products = new HashMap<>();

    public Map<UUID, Integer> getProducts() {
        return Collections.unmodifiableMap(products);
    }


    public void addProduct(UUID id) {
        /// Проверяем, есть ли уже этот товар в корзине
        if (products.containsKey(id)) {
            int oldCount = products.get(id);
            int newCount = oldCount + 1;
            products.put(id, newCount);
        } else {
            products.put(id, 1);
        }
    }
}
