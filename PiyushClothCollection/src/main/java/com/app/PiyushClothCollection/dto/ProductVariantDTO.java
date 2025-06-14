package com.app.PiyushClothCollection.dto;

import java.math.BigDecimal;
import java.util.List;

import com.app.PiyushClothCollection.entity.ProductVariant;


public class ProductVariantDTO {
	 
//		private String id;
	    
	    private String variantId;

	    private String productId;

	    private String sku;

	    private String size;  // e.g. “S”, “M”, “L” (nullable)

	    private String color; // nullable
	    
	    private String work;
	    
	    private String type;
	    
	    private String fabric;
	    
	    private String barcode;

	    private BigDecimal additionalPrice; // can be 0

	    private Integer stockQty;

	    private Integer threshold; // when stock ≤ threshold, show low-stock

	    private String warehouseId; // which warehouse holds this SKU

	    private String createdAt;

		private List<ProductImageDTO> productImages;

		private String imageId;
		private String imageName;
		private String imageUrl;

	public String getImageId() {
		return imageId;
	}

	public void setImageId(String imageId) {
		this.imageId = imageId;
	}

	public String getImageName() {
		return imageName;
	}

	public void setImageName(String imageName) {
		this.imageName = imageName;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public List<ProductImageDTO> getProductImages() {
		return productImages;
	}

	public void setProductImages(List<ProductImageDTO> productImages) {
		this.productImages = productImages;
	}

	public String getVariantId() {
			return variantId;
		}



		public void setVariantId(String variantId) {
			this.variantId = variantId;
		}



		public String getProductId() {
			return productId;
		}



		public void setProductId(String productId) {
			this.productId = productId;
		}



		public String getSku() {
			return sku;
		}



		public void setSku(String sku) {
			this.sku = sku;
		}



		public String getSize() {
			return size;
		}



		public void setSize(String size) {
			this.size = size;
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



		public String getBarcode() {
			return barcode;
		}



		public void setBarcode(String barcode) {
			this.barcode = barcode;
		}



		public BigDecimal getAdditionalPrice() {
			return additionalPrice;
		}



		public void setAdditionalPrice(BigDecimal additionalPrice) {
			this.additionalPrice = additionalPrice;
		}



		public Integer getStockQty() {
			return stockQty;
		}



		public void setStockQty(Integer stockQty) {
			this.stockQty = stockQty;
		}



		public Integer getThreshold() {
			return threshold;
		}



		public void setThreshold(Integer threshold) {
			this.threshold = threshold;
		}



		public String getWarehouseId() {
			return warehouseId;
		}



		public void setWarehouseId(String warehouseId) {
			this.warehouseId = warehouseId;
		}



		public String getCreatedAt() {
			return createdAt;
		}



		public void setCreatedAt(String createdAt) {
			this.createdAt = createdAt;
		}



		public static ProductVariantDTO fromEntity(ProductVariant productVariant) {
			ProductVariantDTO productVariantDTO = new ProductVariantDTO();
			
			productVariantDTO.setAdditionalPrice(productVariant.getAdditionalPrice());
			productVariantDTO.setBarcode(productVariant.getBarcode());
			productVariantDTO.setColor(productVariant.getColor());
			productVariantDTO.setCreatedAt(productVariant.getCreatedAt());
			productVariantDTO.setFabric(productVariant.getFabric());
			productVariantDTO.setProductId(productVariant.getProductId());
			productVariantDTO.setSize(productVariant.getSize());
			productVariantDTO.setSku(productVariant.getSku());
			productVariantDTO.setStockQty(productVariant.getStockQty());
			productVariantDTO.setThreshold(productVariant.getThreshold());
			productVariantDTO.setType(productVariant.getType());
			productVariantDTO.setVariantId(productVariant.getVariantId());
			productVariantDTO.setWarehouseId(productVariant.getWarehouseId());
			productVariantDTO.setWork(productVariant.getWork());
			productVariantDTO.setImageId(productVariant.getImageId());
			productVariantDTO.setImageName(productVariant.getImageName());
			productVariantDTO.setImageUrl(productVariant.getImageUrl());
			
			return productVariantDTO;
		}
		
		public static ProductVariant toEntity(ProductVariantDTO productVariantDTO) {
			ProductVariant productVariant = new ProductVariant();
			
			productVariant.setAdditionalPrice(productVariantDTO.getAdditionalPrice());
			productVariant.setBarcode(productVariantDTO.getBarcode());
			productVariant.setColor(productVariantDTO.getColor());
			productVariant.setCreatedAt(productVariantDTO.getCreatedAt());
			productVariant.setFabric(productVariantDTO.getFabric());
			productVariant.setProductId(productVariantDTO.getProductId());
			productVariant.setSize(productVariantDTO.getSize());
			productVariant.setSku(productVariantDTO.getSku());
			productVariant.setStockQty(productVariantDTO.getStockQty());
			productVariant.setThreshold(productVariantDTO.getThreshold());
			productVariant.setType(productVariantDTO.getType());
			productVariant.setVariantId(productVariantDTO.getVariantId());
			productVariant.setWarehouseId(productVariantDTO.getWarehouseId());
			productVariant.setWork(productVariantDTO.getWork());


			return productVariant;
		}
		
		
		
}