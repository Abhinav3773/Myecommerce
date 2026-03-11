package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.util.List;

import com.app.PiyushClothCollection.dto.ProductVariantDTO;
import org.springframework.web.bind.annotation.PathVariable;

import com.app.PiyushClothCollection.dto.ProductDTO;
import com.app.PiyushClothCollection.entity.Product;

public interface ProductService {

	public List<ProductDTO> getAllProduct() throws IOException;
	
	public ProductDTO getProduct(String id) throws IOException;
	
	public ProductDTO getProductWithVariant(String productId, String variantId) throws IOException;
	
	
	public Product createProduct(ProductDTO productDTO) throws IOException;

	public Product createVariant(String productId, ProductVariantDTO productVariantDTO) throws IOException;
	
	public Product updateProduct(String id, ProductDTO productDTO) throws IOException;
	
	public Product deleteProduct(String id) throws IOException;
	
	public Product deleteProductVariant(String id, String variantId) throws IOException;
	
	public List<ProductDTO> getProductsByCategory(String categoryName) throws IOException;
	
	public List<Product> filterProducts(List<String> color, List<String> work, List<String> type, List<String> fabric, List<String> categoryName,  Double minPrice, Double maxPrice) throws IOException;
	
}
