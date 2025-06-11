package com.app.PiyushClothCollection.dto;

import com.app.PiyushClothCollection.entity.CartItem;

public class CartItemDTO {
	
    private String id;
    private String userId;  
    private String productId;
    private String variantId;      
    private Integer quantity;
    private String addedAt;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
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
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public String getAddedAt() {
		return addedAt;
	}
	public void setAddedAt(String addedAt) {
		this.addedAt = addedAt;
	}
    
	public static CartItem toEntity(CartItemDTO cartItemDTO) {
		
		CartItem cartItem = new CartItem();
		cartItem.setAddedAt(cartItemDTO.getAddedAt());
		cartItem.setId(cartItemDTO.getId());
		cartItem.setProductId(cartItemDTO.getProductId());
		cartItem.setQuantity(cartItemDTO.getQuantity());
		cartItem.setUserId(cartItemDTO.getUserId());
		cartItem.setVariantId(cartItemDTO.getVariantId());
		return cartItem;
	}
	
	public static CartItemDTO fromEntity(CartItem cartItem) {
		
		CartItemDTO cartItemDTO = new CartItemDTO();
		cartItemDTO.setAddedAt(cartItem.getAddedAt());
		cartItemDTO.setId(cartItem.getId());
		cartItemDTO.setProductId(cartItem.getProductId());
		cartItemDTO.setQuantity(cartItem.getQuantity());
		cartItemDTO.setUserId(cartItem.getUserId());
		cartItemDTO.setVariantId(cartItem.getVariantId());
		return cartItemDTO;
	}
    
}