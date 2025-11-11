package com.goodsroad.repo;

import com.goodsroad.domain.Product;
import com.goodsroad.domain.Shop;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByTitleContainingIgnoreCase(String q);
    List<Product> findByShop(Shop shop);
}
