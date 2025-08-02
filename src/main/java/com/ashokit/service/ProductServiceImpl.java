package com.ashokit.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashokit.entity.Product;
import com.ashokit.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired ProductRepository repo;
	
	@Override
	public List<Product> getAllProducts() {
		return repo.findAll();
		
	}

	@Override
	public Product getProductById(int id) {
		Optional<Product> opt = repo.findById(id);
		
		if ( opt.isPresent() )
		{
			return opt.get();
		}
		else
		{
			return null;
		}
	}

	@Override
	public Product saveProduct(Product product) {
		return repo.save(product);
		
	}

	@Override
	public Product updateProduct(int id, Product product) {
		product.setId(id);
		return repo.save(product);
		
	}

	@Override
	public Product patchProduct(int id, Map<String, Object> updates) {
		Product product = repo.findById(id).orElse(null);
		if ( product != null )
		{
			if ( updates.containsKey("name"))
			{
				product.setName( (String) updates.get("name") );
			}
			if ( updates.containsKey("price") )
			{
				product.setPrice( Double.parseDouble(updates.get("price").toString()) );
			}
			return repo.save(product);
		}
		return null;
	}

	@Override
	public void deleteProduct(int id) {
		repo.deleteById(id);
		
	}

}
