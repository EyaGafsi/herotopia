package org.example.herotopia.service;

import org.example.herotopia.entity.Product;
import org.example.herotopia.entity.User;

import java.util.List;

public interface ProductService{

     Product createProduct(Long sellerId, Product product);

     List<Product> getAllProducts() ;

     Product getProductById(Long productId) ;
     List<Product> getProductsBySeller(Long sellerId) ;

     List<Product> getProductsByCategory(String category);

     Product validateProduct(Long id, boolean isValid) ;
     Product updateProduct(Long id, Product updatedProduct) ;

     void deleteProduct(Long id) ;
}