package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product> storageProducts;
    private final Map<UUID, Article> storageArticles;

    public StorageService () {
        this.storageProducts = new HashMap<>();
        this.storageArticles = new HashMap<>();
        initData();
    }

    private void initData() {
        Product p1 = new DiscountedProduct(UUID.randomUUID(), "Печенье", 400, 50);
        Product p2 = new FixPriceProduct(UUID.randomUUID(),"Шоколадка", 650);
        Product p3 = new SimpleProduct(UUID.randomUUID(), "Кефир", 370);

        storageProducts.put(p1.getId(), p1);
        storageProducts.put(p2.getId(), p2);
        storageProducts.put(p3.getId(), p3);

        Article a1 = new Article(UUID.randomUUID(), "Молоко", "то ведь то самое молоко. Об это молочном молоке ходят легенды");
        Article a2 = new Article(UUID.randomUUID(), "Кефир", "то ведь то самый кефир. Кефирный кефир не удел");

        storageArticles.put(a1.getId(), a1);
        storageArticles.put(a2.getId(), a2);

    }

    public Collection<Searchable> getAllSearchable() {
        List<Searchable> allSearchable = new ArrayList<>();
        allSearchable.addAll(storageProducts.values());
        allSearchable.addAll(storageArticles.values());
        return allSearchable;
    }
    //TEST
    public Map<UUID, Product> getStorageProducts() {
        return storageProducts;
    }

    public Map<UUID, Article> getStorageArticles() {
        return  storageArticles;
    }

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(storageProducts.get(id));
    }
}
