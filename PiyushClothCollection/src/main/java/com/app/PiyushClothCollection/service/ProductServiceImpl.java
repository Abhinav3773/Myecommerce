package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.app.PiyushClothCollection.dto.ProductVariantDTO;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationOperation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.aggregation.ProjectionOperation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.PiyushClothCollection.dto.ProductDTO;
import com.app.PiyushClothCollection.entity.Category;
import com.app.PiyushClothCollection.entity.Product;
import com.app.PiyushClothCollection.entity.ProductVariant;
import com.app.PiyushClothCollection.repository.CategoryRepository;
import com.app.PiyushClothCollection.repository.ProductRepository;
import com.app.PiyushClothCollection.repository.ProductVariantRepository;


import java.util.stream.Collectors;

@Service
@Transactional
public class ProductServiceImpl implements ProductService{
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private ProductVariantRepository productVarientRepository;
	
	@Autowired
	private CategoryRepository categoryRepository;
	
	@Autowired
	private MongoTemplate mongoTemplate;
	
	@Override
	public List<ProductDTO> getAllProduct() throws IOException {
		List<Product> productList = productRepository.findAll();
		List<ProductDTO> productDTOList = new ArrayList<>();
		productList.forEach(prod -> {
			ProductDTO productDTO = ProductDTO.fromEntity(prod);
			productDTOList.add(productDTO);
		});
		return productDTOList;
	}


	@Override
	public ProductDTO getProduct(String id) throws IOException {
		Product product = productRepository.findById(id).orElseThrow(()-> new IOException("Product not found.."));
//		System.out.println("Product : " + product.getProductVariants().get(0).getVariantId());
		ProductDTO productDTO = ProductDTO.fromEntity(product);
		return productDTO;
	}
	
	@Override
	public ProductDTO getProductWithVariant(String productId, String variantId) throws IOException {
		Product product = productRepository.findByProductId(productId).orElseThrow(()-> new IOException("Product not found.."));
		System.out.println("Product : " + product.getProductId());
		ProductVariant productVariant = productRepository.findVariantByVariantId(productId, variantId);
		product.setProductVariants(List.of(productVariant));
		ProductDTO productDTO = ProductDTO.fromEntity(product);
		return productDTO;
	}


	@Override
	public Product createProduct(ProductDTO productDTO) throws IOException {
		Optional<Product> optional = productRepository.findByProductId(productDTO.getProductId());
		Product existingProduct = optional.orElse(null);
		if (existingProduct != null) {
			throw new IOException("Product with same productId already exists!!");
		}
		Product product = ProductDTO.toEntity(productDTO);
		productRepository.save(product);
		return product;
	}

	public Product createVariant(String id, ProductVariantDTO productVariantDTO) throws IOException{
		Product product = productRepository.findById(id).orElseThrow(()-> new IOException("Product not found.."));
		ProductVariant productVariantCheck = productRepository.findVariantByVariantId(id, productVariantDTO.getVariantId());

		if(productVariantCheck != null){
			throw new IOException("Variant with same variantId is already exsist!!");
		}
		ProductVariant productVariant = ProductVariantDTO.toEntity(productVariantDTO);
		List<ProductVariant> productVariants = product.getProductVariants();
		productVariants.add(productVariant);
		product.setProductVariants(productVariants);
		productRepository.save(product);
		return product;
	}

	@Override
	public Product updateProduct(String id, ProductDTO productDTO) throws IOException {
		Product product = productRepository.findById(id).orElseThrow(()-> new IOException("Product not found.."));
		product.setId(productDTO.getId());
		product.setBasePrice(productDTO.getBasePrice());
		product.setCategoryName(productDTO.getCategoryName());
		product.setCreatedAt(productDTO.getCreatedAt());
		product.setDescription(productDTO.getDescription());
		product.setDiscountPercent(productDTO.getDiscountPercent());
		product.setName(productDTO.getName());
		product.setProductId(productDTO.getProductId());
		product.setStatus(productDTO.getStatus());
		product.setTaxPercent(productDTO.getTaxPercent());
		product.setSupplierId(productDTO.getSupplierId());
		
		product.setProductVariants(productDTO.getProductVariants());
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
	public Product deleteProductVariant(String id, String variantId) throws IOException {
		Product product = productRepository.findById(id)
		        .orElseThrow(() -> new IOException("Product not found.."));

		    // Remove the variant with the given variantId
		    List<ProductVariant> updatedVariants = product.getProductVariants().stream()
		        .filter(variant -> !variant.getVariantId().equals(variantId))
		        .collect(Collectors.toList());

		    // If no variant was removed, throw exception
		    if (updatedVariants.size() == product.getProductVariants().size()) {
		        throw new IOException("Variant not found for this product.");
		    }

		    product.setProductVariants(updatedVariants);
		    productRepository.save(product);
		    return product;
	}

	@Override
	public List<ProductDTO> getProductsByCategory(String categoryName) throws IOException {
		List<Product> products  = productRepository.findByCategoryNameIgnoreCase(categoryName);
		if (products.isEmpty()) {
			throw new IOException("Category not found with name: " + categoryName);
		}

		return products.stream()
				.map(ProductDTO::fromEntity)
				.collect(Collectors.toList());
	}

//	@Override
//	public List<Product> filterProducts(String color, String work, String type, String fabric) {
//	    Query query = new Query();
//
//	    if (color != null && !color.isEmpty()) {
//	        query.addCriteria(Criteria.where("productVariants.color").regex("^" + color + "$", "i")); // case-insensitive match
//	    }
//	    if (work != null && !work.isEmpty()) {
//	        query.addCriteria(Criteria.where("productVariants.work").regex("^" + work + "$", "i"));
//	    }
//	    if (type != null && !type.isEmpty()) {
//	        query.addCriteria(Criteria.where("productVariants.type").regex("^" + type + "$", "i"));
//	    }
//	    if (fabric != null && !fabric.isEmpty()) {
//	        query.addCriteria(Criteria.where("productVariants.fabric").regex("^" + fabric + "$", "i"));
//	    }
//	    return mongoTemplate.find(query, Product.class);
//	}
	

//	@Override
//	public List<Product> filterProducts(String color, String work, String type, String fabric, Double minPrice, Double maxPrice) {
//		Query query = new Query();
//
//		// Build criteria for at least one matching variant
//		List<Criteria> variantCriteria = new ArrayList<>();
//		if (color != null && !color.isEmpty()) {
//			variantCriteria.add(Criteria.where("productVariants.color").regex("^" + color + "$", "i"));
//		}
//		if (work != null && !work.isEmpty()) {
//			variantCriteria.add(Criteria.where("productVariants.work").regex("^" + work + "$", "i"));
//		}
//		if (type != null && !type.isEmpty()) {
//			variantCriteria.add(Criteria.where("productVariants.type").regex("^" + type + "$", "i"));
//		}
//		if (fabric != null && !fabric.isEmpty()) {
//			variantCriteria.add(Criteria.where("productVariants.fabric").regex("^" + fabric + "$", "i"));
//		}
//		if (!variantCriteria.isEmpty()) {
//			query.addCriteria(new Criteria().andOperator(variantCriteria.toArray(new Criteria[0])));
//		}
//
//		List<Product> products = mongoTemplate.find(query, Product.class);
//
//		// Now filter productVariants in-memory for each product, including price range
//		return products.stream().map(product -> {
//					List<ProductVariant> filteredVariants = product.getProductVariants().stream()
//							.filter(variant -> {
//								boolean matches = true;
//								if (color != null && !color.isEmpty()) {
//									matches &= variant.getColor() != null && variant.getColor().equalsIgnoreCase(color);
//								}
//								if (work != null && !work.isEmpty()) {
//									matches &= variant.getWork() != null && variant.getWork().equalsIgnoreCase(work);
//								}
//								if (type != null && !type.isEmpty()) {
//									matches &= variant.getType() != null && variant.getType().equalsIgnoreCase(type);
//								}
//								if (fabric != null && !fabric.isEmpty()) {
//									matches &= variant.getFabric() != null && variant.getFabric().equalsIgnoreCase(fabric);
//								}
//
//								// Calculate final price
//								BigDecimal basePrice = product.getBasePrice() != null ? product.getBasePrice() : BigDecimal.ZERO;
//								BigDecimal additionalPrice = variant.getAdditionalPrice() != null ? variant.getAdditionalPrice() : BigDecimal.ZERO;
//								int discountPercent = product.getDiscountPercent() != null ? product.getDiscountPercent() : 0;
//
//								BigDecimal priceBeforeDiscount = basePrice.add(additionalPrice);
//								BigDecimal discount = priceBeforeDiscount.multiply(BigDecimal.valueOf(discountPercent)).divide(BigDecimal.valueOf(100));
//								BigDecimal finalPrice = priceBeforeDiscount.subtract(discount);
//
//								if (minPrice != null && finalPrice.doubleValue() < minPrice) {
//									matches = false;
//								}
//								if (maxPrice != null && finalPrice.doubleValue() > maxPrice) {
//									matches = false;
//								}
//								return matches;
//							})
//							.collect(Collectors.toList());
//					product.setProductVariants(filteredVariants);
//					return product;
//				}).filter(product -> !product.getProductVariants().isEmpty())
//				.collect(Collectors.toList());
//	}



	@Override
	public List<Product> filterProducts(List<String> color, List<String> work, List<String> type, List<String> fabric, List<String> categoryName, Double minPrice, Double maxPrice) throws IOException{
		Query query = new Query();

		List<Criteria> variantCriteria = new ArrayList<>();
		if (color != null && !color.isEmpty()) {
			variantCriteria.add(Criteria.where("productVariants.color").in(color));
		}
		if (work != null && !work.isEmpty()) {
			variantCriteria.add(Criteria.where("productVariants.work").in(work));
		}
		if (type != null && !type.isEmpty()) {
			variantCriteria.add(Criteria.where("productVariants.type").in(type));
		}
		if (fabric != null && !fabric.isEmpty()) {
			variantCriteria.add(Criteria.where("productVariants.fabric").in(fabric));
		}
		if (categoryName != null && !categoryName.isEmpty()) {
			variantCriteria.add(Criteria.where("categoryName").in(categoryName));
		}
		if (!variantCriteria.isEmpty()) {
			query.addCriteria(new Criteria().andOperator(variantCriteria.toArray(new Criteria[0])));
		}

		List<Product> products = mongoTemplate.find(query, Product.class);

		return products.stream().map(product -> {
					// In-memory filter for variants and categoryName
					if (categoryName != null && !categoryName.isEmpty() &&
							(product.getCategoryName() == null || categoryName.stream().noneMatch(c -> c.equalsIgnoreCase(product.getCategoryName())))) {
						return null;
					}
					List<ProductVariant> filteredVariants = product.getProductVariants().stream()
							.filter(variant -> {
								boolean matches = true;
								if (color != null && !color.isEmpty()) {
									matches &= variant.getColor() != null && color.stream().anyMatch(c -> c.equalsIgnoreCase(variant.getColor()));
								}
								if (work != null && !work.isEmpty()) {
									matches &= variant.getWork() != null && work.stream().anyMatch(w -> w.equalsIgnoreCase(variant.getWork()));
								}
								if (type != null && !type.isEmpty()) {
									matches &= variant.getType() != null && type.stream().anyMatch(t -> t.equalsIgnoreCase(variant.getType()));
								}
								if (fabric != null && !fabric.isEmpty()) {
									matches &= variant.getFabric() != null && fabric.stream().anyMatch(f -> f.equalsIgnoreCase(variant.getFabric()));
								}

								BigDecimal basePrice = product.getBasePrice() != null ? product.getBasePrice() : BigDecimal.ZERO;
								BigDecimal additionalPrice = variant.getAdditionalPrice() != null ? variant.getAdditionalPrice() : BigDecimal.ZERO;
								int discountPercent = product.getDiscountPercent() != null ? product.getDiscountPercent() : 0;

								BigDecimal priceBeforeDiscount = basePrice.add(additionalPrice);
								BigDecimal discount = priceBeforeDiscount.multiply(BigDecimal.valueOf(discountPercent)).divide(BigDecimal.valueOf(100));
								BigDecimal finalPrice = priceBeforeDiscount.subtract(discount);

								if (minPrice != null && finalPrice.doubleValue() < minPrice) {
									matches = false;
								}
								if (maxPrice != null && finalPrice.doubleValue() > maxPrice) {
									matches = false;
								}
								return matches;
							})
							.collect(Collectors.toList());
					product.setProductVariants(filteredVariants);
					return product;
				}).filter(product -> !product.getProductVariants().isEmpty())
				.collect(Collectors.toList());
	}
	
	


	

}
