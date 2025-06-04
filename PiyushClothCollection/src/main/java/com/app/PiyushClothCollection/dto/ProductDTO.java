package com.app.PiyushClothCollection.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.app.PiyushClothCollection.entity.Product;


public class ProductDTO {
	private String id;
    
    private String productId;

    private String name;

    private String description; // optional

    private String categoryId;

    private BigDecimal basePrice;

    private Integer discountPercent; // nullable

    private Integer taxPercent; // nullable, default 18%

    private String status;

    private LocalDateTime createdAt;
    
    private String color;  // (Blue/ Red/ Pink...)
    
    private String work;   // (Plain/ Printed/ Sequence...)
    
    private String type;   // (Banarasi/ Ambroidery.....)
    
    private String fabric; // (Silk/ Cotton...)
    
    private int stock;

//    public enum Status {
//        ACTIVE,
//        INACTIVE
//    }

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

	public String getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(String categoryId) {
		this.categoryId = categoryId;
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

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getWork() {
		return work;
	}

	public void setWork(String work) {
		this.work = work;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getFabric() {
		return fabric;
	}

	public void setFabric(String fabric) {
		this.fabric = fabric;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}
    
	
	
	public static ProductDTO fromEntity(Product product) {
		ProductDTO productDTO = new ProductDTO();
		productDTO.setId(product.getId());
		productDTO.setBasePrice(product.getBasePrice());
		productDTO.setCategoryId(product.getCategoryId());
		productDTO.setColor(product.getColor());
		productDTO.setCreatedAt(product.getCreatedAt());
		productDTO.setDescription(product.getDescription());
		productDTO.setDiscountPercent(product.getDiscountPercent());
		productDTO.setFabric(product.getFabric());
		productDTO.setName(product.getName());
		productDTO.setProductId(product.getProductId());
		productDTO.setStatus(product.getStatus());
		productDTO.setStock(product.getStock());
		productDTO.setTaxPercent(product.getTaxPercent());
		productDTO.setType(product.getType());
		productDTO.setWork(product.getWork());
		
		return productDTO;
		
	}
	
	public static Product toEntity(ProductDTO productDTO) {
		Product product = new Product();
		product.setId(null);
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
		return product;
		
	}
	
	
}
