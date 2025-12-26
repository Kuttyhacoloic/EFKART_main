package com.efarmkart.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.efarmkart.app.model.Product;
import com.efarmkart.app.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepo;
    
    public List<Product> getAllProduct() {
    	return productRepo.findAll();
    	}

    public Product createProduct(Product product) {
        return productRepo.save(product);
    }

    public Optional<Product> getProductById(Long id) {
        return productRepo.findById(id);
    }

	public Product findByName(String productName) {
		// TODO Auto-generated method stub
		return productRepo.getByName(productName);
	}

	public Product findByCode(String productCode) {
		return productRepo.findByCode(productCode);
	}

	public String deleteById(Long id) {
		 productRepo.deleteById(id);
		 return null;
	}

	public Product updateProduct(Long id, Product updatedProduct) {
	    return productRepo.findById(id)
	            .map(existing -> {
	                existing.setName(updatedProduct.getName());
	                existing.setPrice(updatedProduct.getPrice());
	                existing.setStatus(updatedProduct.getStatus());
	                return productRepo.save(existing);
	            })
	            .orElseThrow(() -> new RuntimeException("Product not found"));
	}



   
}
