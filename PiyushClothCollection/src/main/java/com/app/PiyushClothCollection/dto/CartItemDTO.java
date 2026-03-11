package com.app.PiyushClothCollection.dto;

import com.app.PiyushClothCollection.entity.CartItem;

public class CartItemDTO {

	private String productId;
	private String variantId;
	private String productName;
	private String variantName;
	private String productImageUrl;
	private Double pricePerUnit;
	private Integer quantity;
	private Double totalPrice;
	private Boolean isAvailable;

	public String getProductId() {
		return productId;
	}

	public void setProductId(String productId) {
		this.productId = productId;
	}

	public String getVariantId() {
		return variantId;
	}

	public void setVariantId(String variantId) {
		this.variantId = variantId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getVariantName() {
		return variantName;
	}

	public void setVariantName(String variantName) {
		this.variantName = variantName;
	}

	public String getProductImageUrl() {
		return productImageUrl;
	}

	public void setProductImageUrl(String productImageUrl) {
		this.productImageUrl = productImageUrl;
	}

	public Double getPricePerUnit() {
		return pricePerUnit;
	}

	public void setPricePerUnit(Double pricePerUnit) {
		this.pricePerUnit = pricePerUnit;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Double getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(Double totalPrice) {
		this.totalPrice = totalPrice;
	}

	public Boolean getAvailable() {
		return isAvailable;
	}

	public void setAvailable(Boolean available) {
		isAvailable = available;
	}

	public static CartItem toEntity(CartItemDTO cartItemDTO) {
		
		CartItem cartItem = new CartItem();
		cartItem.setAvailable(cartItemDTO.getAvailable());
		cartItem.setPricePerUnit(cartItemDTO.getPricePerUnit());
		cartItem.setProductName(cartItemDTO.getProductName());
		cartItem.setTotalPrice(cartItemDTO.getTotalPrice());
		cartItem.setProductImageUrl(cartItemDTO.getProductImageUrl());
		cartItem.setVariantName(cartItemDTO.getVariantName());
		cartItem.setQuantity(cartItemDTO.getQuantity());
		cartItem.setProductId(cartItemDTO.getProductId());
		cartItem.setVariantId(cartItemDTO.getVariantId());

		return cartItem;
	}
	
	public static CartItemDTO fromEntity(CartItem cartItem) {
		
		CartItemDTO cartItemDTO = new CartItemDTO();

		cartItemDTO.setAvailable(cartItem.getAvailable());
		cartItemDTO.setPricePerUnit(cartItem.getPricePerUnit());
		cartItemDTO.setProductName(cartItem.getProductName());
		cartItemDTO.setTotalPrice(cartItem.getTotalPrice());
		cartItemDTO.setProductImageUrl(cartItem.getProductImageUrl());
		cartItemDTO.setVariantName(cartItem.getVariantName());
		cartItemDTO.setQuantity(cartItem.getQuantity());
		cartItemDTO.setProductId(cartItem.getProductId());
		cartItemDTO.setVariantId(cartItem.getVariantId());

		return cartItemDTO;
	}
    
}