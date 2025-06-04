package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.PiyushClothCollection.dto.ProductDTO;
import com.app.PiyushClothCollection.entity.Category;
import com.app.PiyushClothCollection.entity.Product;
import com.app.PiyushClothCollection.repository.CategoryRepository;
import com.app.PiyushClothCollection.repository.ProductRepository;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductServiceImpl implements ProductService{
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private CategoryRepository categoryRepository;
	
	@Autowired
	private MongoTemplate mongoTemplate;

	@Override
	public ProductDTO getProduct(String id) throws IOException {
		Product product = productRepository.findById(id).orElseThrow(()-> new IOException("Product not found.."));
		ProductDTO productDTO = ProductDTO.fromEntity(product);
		return productDTO;
	}

	@Override
	public Product createProduct(ProductDTO productDTO) throws IOException {
//		Product checkProduct = productRepository.findById(productDTO.getId()).orElse(null);
//		if(checkProduct != null) {
//			throw new IOException ("Product Already Exsist");
//		}
		Product product = ProductDTO.toEntity(productDTO);
		productRepository.save(product);
		return product;
	}

	@Override
	public Product updateProduct(String id, ProductDTO productDTO) throws IOException {
		Product product = productRepository.findById(id).orElseThrow(()-> new IOException("Product not found.."));
		product.setId(productDTO.getId());
		product.setBasePrice(productDTO.getBasePrice());
		product.setCategoryId(productDTO.getCategoryId());
		product.setColor(productDTO.getColor());
		product.setCreatedAt(productDTO.getCreatedAt());
		product.setDescription(productDTO.getDescription());
		product.setDiscountPercent(productDTO.getDiscountPercent());
		product.setFabric(productDTO.getFabric());
		product.setName(productDTO.getName());
		product.setProductId(productDTO.getProductId());
		product.setStatus(productDTO.getStatus());
		product.setStock(productDTO.getStock());
		product.setTaxPercent(productDTO.getTaxPercent());
		product.setType(productDTO.getType());
		product.setWork(productDTO.getWork());
		productRepository.save(product);
		return product;
	}

	@Override
	public Product deleteProduct(String id) throws IOException {
		Product product = productRepository.findById(id).orElseThrow(()-> new IOException("Product not found.."));
		productRepository.deleteById(id);
		return product;
	}

	@Override
	public List<ProductDTO> getProductsByCategory(String categoryName) throws IOException {
		Optional<Category> categoryOpt = categoryRepository.findByCategoryNameIgnoreCase(categoryName);
	    if (categoryOpt.isEmpty()) {
	        throw new IOException("Category not found with name: " + categoryName);
	    }

	    String categoryId = categoryOpt.get().getCategoryId();
	    List<Product> products = productRepository.findByCategoryId(categoryId);

	    return products.stream()
	    		.map(ProductDTO::fromEntity)
	               .collect(Collectors.toList());

	}

	@Override
	public List<Product> filterProducts(String color, String work, String type, String fabric) {
	    Query query = new Query();

	    if (color != null && !color.isEmpty()) {
	        query.addCriteria(Criteria.where("color").regex("^" + color + "$", "i")); // case-insensitive match
	    }
	    if (work != null && !work.isEmpty()) {
	        query.addCriteria(Criteria.where("work").regex("^" + work + "$", "i"));
	    }
	    if (type != null && !type.isEmpty()) {
	        query.addCriteria(Criteria.where("type").regex("^" + type + "$", "i"));
	    }
	    if (fabric != null && !fabric.isEmpty()) {
	        query.addCriteria(Criteria.where("fabric").regex("^" + fabric + "$", "i"));
	    }

	    return mongoTemplate.find(query, Product.class);
	}

}
