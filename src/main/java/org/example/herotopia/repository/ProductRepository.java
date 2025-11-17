package org.example.herotopia.repository;

import org.example.herotopia.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findBySeller_UserId(Long userId);

    List<Product> findByCategoryIgnoreCase(String category);

    List<Product> findByIsValidated(boolean validated);
}
