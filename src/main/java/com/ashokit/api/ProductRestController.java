package com.ashokit.api;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.entity.Product;
import com.ashokit.service.ProductService;

@RestController
public class ProductRestController {

	@Autowired
	ProductService service;
	
	@GetMapping()
	public ResponseEntity<List<Product>> getAll()
	{
		List<Product> lst = service.getAllProducts();
		
		return new ResponseEntity<>(lst, HttpStatus.OK);
	}
	
	@GetMapping( value = "/{id}")
	public ResponseEntity<Product> getProduct(@PathVariable Integer id)
	{
		Product pro = service.getProductById(id);
		if ( pro != null )
		{
			return new ResponseEntity<>(pro, HttpStatus.OK);
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@PostMapping ( value = "/{create}" )
	public ResponseEntity<Product> createProduct(@RequestBody Product product)
	{
		Product prod = service.saveProduct(product);
		
		return new ResponseEntity<>(prod, HttpStatus.CREATED);
	}
	
	@PutMapping ( value = "/{id}" )
	public ResponseEntity<Product> update(@PathVariable Integer id, @RequestBody Product product)
	{
		Product updated = service.updateProduct(id, product);
		
		return new ResponseEntity<>(updated, HttpStatus.OK);
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<Product> patch(@PathVariable Integer id, @RequestBody Map<String, Object> updates)
	{
		Product patched = service.patchProduct(id, updates);
		
		if ( patched != null )
		{
			return new ResponseEntity<>(patched, HttpStatus.OK);
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@DeleteMapping( value = "/{id}" )
	public ResponseEntity<String> delete(@PathVariable Integer id)
	{
		Product product = service.getProductById(id);
		
		if ( product != null )
		{
			service.deleteProduct(id);
			return new ResponseEntity<>("Product deleted successfully", HttpStatus.OK);
		}
		return new ResponseEntity<>("Product not found", HttpStatus.NOT_FOUND);
	}
	
	
}
