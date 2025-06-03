package com.app.PiyushClothCollection.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;

import java.time.LocalDateTime;

@Document(collection = "wishlists")
public class WishlistItem {

    @Id
    private String id;

    @DBRef
    private User userId;

    @DBRef
    private ProductVariant variantId;

    private LocalDateTime addedAt;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public User getUserId() {
		return userId;
	}

	public void setUserId(User userId) {
		this.userId = userId;
	}

	public ProductVariant getVariantId() {
		return variantId;
	}

	public void setVariantId(ProductVariant variantId) {
		this.variantId = variantId;
	}

	public LocalDateTime getAddedAt() {
		return addedAt;
	}

	public void setAddedAt(LocalDateTime addedAt) {
		this.addedAt = addedAt;
	}

	@Override
	public String toString() {
		return "WishlistItem [id=" + id + ", userId=" + userId + ", variantId=" + variantId + ", addedAt=" + addedAt
				+ "]";
	}
    
}
