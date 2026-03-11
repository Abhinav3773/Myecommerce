package com.app.PiyushClothCollection.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.app.PiyushClothCollection.entity.Product;
import com.app.PiyushClothCollection.entity.ProductVariant;

import com.fasterxml.jackson.annotation.JsonInclude;
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductDTO {
	
	private String id;
    
    private String productId;

    private String name;

    private String description; 

    private String categoryName;

    private BigDecimal basePrice;

    private Integer discountPercent; 

    private Integer taxPercent; 

    private String status;

    private String createdAt;
    
    private String supplierId;
    
    List<ProductVariant> productVariants;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getProductId() {
		return productId;
	}

	public void setProductId(String productId) {
		this.productId = productId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public BigDecimal getBasePrice() {
		return basePrice;
	}

	public void setBasePrice(BigDecimal basePrice) {
		this.basePrice = basePrice;
	}

	public Integer getDiscountPercent() {
		return discountPercent;
	}

	public void setDiscountPercent(Integer discountPercent) {
		this.discountPercent = discountPercent;
	}

	public Integer getTaxPercent() {
		return taxPercent;
	}

	public void setTaxPercent(Integer taxPercent) {
		this.taxPercent = taxPercent;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

	public String getSupplierId() {
		return supplierId;
	}

	public void setSupplierId(String supplierId) {
		this.supplierId = supplierId;
	}

	
	public List<ProductVariant> getProductVariants() {
		return productVariants;
	}

	public void setProductVariants(List<ProductVariant> productVariants) {
		this.productVariants = productVariants;
	}

	public static ProductDTO fromEntity(Product product) {
		ProductDTO productDTO = new ProductDTO();
		productDTO.setId(product.getId());
		productDTO.setBasePrice(product.getBasePrice());
		productDTO.setCategoryName(product.getCategoryName());
		productDTO.setCreatedAt(product.getCreatedAt());
		productDTO.setDescription(product.getDescription());
		productDTO.setDiscountPercent(product.getDiscountPercent());
		productDTO.setName(product.getName());
		productDTO.setProductId(product.getProductId());
		productDTO.setStatus(product.getStatus());
		productDTO.setTaxPercent(product.getTaxPercent());
		productDTO.setSupplierId(product.getSupplierId());
		productDTO.setProductVariants(product.getProductVariants());

		return productDTO;
		
	}
	
	public static Product toEntity(ProductDTO productDTO) {
		Product product = new Product();
		product.setId(null);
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

		return product;
		
	}
	
	
}
