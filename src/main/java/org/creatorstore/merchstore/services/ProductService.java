package org.creatorstore.merchstore.services;

import jakarta.validation.Valid;
import org.creatorstore.merchstore.entities.Product;
import org.creatorstore.merchstore.repositories.ProductRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createProduct( Product product) {
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product product){
       Product existingProduct = productRepository.findById(id)
               .orElseThrow(()-> new RuntimeException("Product not found with id "+ id));
       existingProduct.setName(product.getName());
       existingProduct.setDescription(product.getDescription());
       existingProduct.setCategory(product.getCategory());
       existingProduct.setPrice(product.getPrice());
       existingProduct.setStockQuantity(product.getStockQuantity());

        return productRepository.save(existingProduct);
    }

    public List<Product> getProducts(){
        return productRepository.findAll();
    }

    public Product getProductById(Long id){

        return productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Product not found with id "+ id));

    }

    public void deleteProduct( Long id){
    productRepository.deleteById(id);
    }
}
