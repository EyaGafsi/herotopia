package org.example.herotopia.service.ServiceImpl;

import org.example.herotopia.entity.Product;
import org.example.herotopia.entity.User;
import org.example.herotopia.repository.ProductRepository;
import org.example.herotopia.repository.UserRepository;
import org.example.herotopia.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ProductServiceImpl implements ProductService {
@Autowired
private ProductRepository productRepository;
@Autowired
private UserRepository userRepository;

public Product createProduct(Long sellerId, Product product) {
    User seller = userRepository.findById(sellerId)
            .orElseThrow(() -> new RuntimeException("Seller not found"));

    product.setSeller(seller);
    product.setValidated(false);
    return productRepository.save(product);
}

public List<Product> getAllProducts() {
    return productRepository.findAll();
}

public Product getProductById(Long productId) {
    return productRepository.findById(productId)
            .orElseThrow(() -> new RuntimeException("Product not found"));
}

public List<Product> getProductsBySeller(Long sellerId) {
    return productRepository.findBySeller_UserId(sellerId);
}

public List<Product> getProductsByCategory(String category) {
    return productRepository.findByCategoryIgnoreCase(category);
}

public Product validateProduct(Long id, boolean isValid) {
    Product product = getProductById(id);
    product.setValidated(isValid);
    return productRepository.save(product);
}

public Product updateProduct(Long id, Product updatedProduct) {
    Product product = getProductById(id);

    product.setName(updatedProduct.getName());
    product.setPrice(updatedProduct.getPrice());
    product.setCategory(updatedProduct.getCategory());
    product.setDescription(updatedProduct.getDescription());
    product.setValidated(updatedProduct.isValidated());

    return productRepository.save(product);
}

public void deleteProduct(Long id) {
    productRepository.deleteById(id);
}
}