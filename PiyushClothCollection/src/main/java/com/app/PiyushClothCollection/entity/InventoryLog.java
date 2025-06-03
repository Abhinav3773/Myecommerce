package com.app.PiyushClothCollection.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "inventoryLogs")
public class InventoryLog {

    @Id
    private String id;

    @DBRef
    private ProductVariant variantId;

    @DBRef
    private Warehouse warehouseId; // optional if single-warehouse

    private Integer changeQty;    // positive = stock‐in, negative = stock‐out

    private String reason;        // e.g. “Sale #1234”, “Return”, “Adjustment”

    private String referenceId;   // e.g. order ID, adjustment ID

    private LocalDateTime createdAt;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public ProductVariant getVariantId() {
		return variantId;
	}

	public void setVariantId(ProductVariant variantId) {
		this.variantId = variantId;
	}

	public Warehouse getWarehouseId() {
		return warehouseId;
	}

	public void setWarehouseId(Warehouse warehouseId) {
		this.warehouseId = warehouseId;
	}

	public Integer getChangeQty() {
		return changeQty;
	}

	public void setChangeQty(Integer changeQty) {
		this.changeQty = changeQty;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getReferenceId() {
		return referenceId;
	}

	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
    
    
    
}