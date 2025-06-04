package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.util.List;


import com.app.PiyushClothCollection.dto.ProductDTO;
import com.app.PiyushClothCollection.entity.Product;

public interface ProductService {

	public ProductDTO getProduct(String id) throws IOException;
	
	public Product createProduct(ProductDTO productDTO) throws IOException;
	
	public Product updateProduct(String id, ProductDTO productDTO) throws IOException;
	
	public Product deleteProduct(String id) throws IOException;
	
	public List<ProductDTO> getProductsByCategory(String categoryName) throws IOException;
	
	public List<Product> filterProducts(String color, String work, String type, String fabric) throws IOException;
	
}
