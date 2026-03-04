package com.klu;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {

    List<Product> findByCategory(String category);

    List<Product> findByCategoryAndPriceGreaterThan(String category, double price);

    long countByCategory(String category);

    @Transactional
    void deleteByName(String name);

    Optional<Product> findByName(String name);
}
