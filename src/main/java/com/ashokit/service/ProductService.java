package com.ashokit.service;

import java.util.List;
import java.util.Map;

import com.ashokit.entity.Product;

public interface ProductService {

	List<Product> getAllProducts();
	
    Product getProductById(int id);
    
    Product saveProduct(Product product);
    
    Product updateProduct(int id, Product product);
    
    Product patchProduct(int id, Map<String, Object> updates);
    
    void deleteProduct(int id);
}
