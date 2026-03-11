package com.app.PiyushClothCollection.dto;

import com.app.PiyushClothCollection.entity.Coupon;

import java.math.BigDecimal;

public class CouponDTO {
private String id;
    
    private String couponId;

    private String code;

    private String description; // nullable

    private Integer discountPercent; // nullable

    private BigDecimal discountAmount; // nullable

    private BigDecimal minOrderAmount; // default 0 if missing

    private String startDate; // nullable

    private String endDate; // nullable

    private Integer usageLimit; // nullable

    private Integer usagePerUser; // nullable

    private String createdAt;

	private String status;

	private String assignToUsers;

	private String assignToProducts;

	private String assignToCategories;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getCouponId() {
		return couponId;
	}

	public void setCouponId(String couponId) {
		this.couponId = couponId;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getDiscountPercent() {
		return discountPercent;
	}

	public void setDiscountPercent(Integer discountPercent) {
		this.discountPercent = discountPercent;
	}

	public BigDecimal getDiscountAmount() {
		return discountAmount;
	}

	public void setDiscountAmount(BigDecimal discountAmount) {
		this.discountAmount = discountAmount;
	}

	public BigDecimal getMinOrderAmount() {
		return minOrderAmount;
	}

	public void setMinOrderAmount(BigDecimal minOrderAmount) {
		this.minOrderAmount = minOrderAmount;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public Integer getUsageLimit() {
		return usageLimit;
	}

	public void setUsageLimit(Integer usageLimit) {
		this.usageLimit = usageLimit;
	}

	public Integer getUsagePerUser() {
		return usagePerUser;
	}

	public void setUsagePerUser(Integer usagePerUser) {
		this.usagePerUser = usagePerUser;
	}

	public String getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getAssignToUsers() {
		return assignToUsers;
	}

	public void setAssignToUsers(String assignToUsers) {
		this.assignToUsers = assignToUsers;
	}

	public String getAssignToProducts() {
		return assignToProducts;
	}

	public void setAssignToProducts(String assignToProducts) {
		this.assignToProducts = assignToProducts;
	}

	public String getAssignToCategories() {
		return assignToCategories;
	}

	public void setAssignToCategories(String assignToCategories) {
		this.assignToCategories = assignToCategories;
	}

	public static CouponDTO fromEntity(Coupon coupon) {
		CouponDTO dto = new CouponDTO();
		dto.setId(coupon.getId());
		dto.setCouponId(coupon.getCouponId());
		dto.setCode(coupon.getCode());
		dto.setDescription(coupon.getDescription());
		dto.setDiscountPercent(coupon.getDiscountPercent());
		dto.setDiscountAmount(coupon.getDiscountAmount());
		dto.setMinOrderAmount(coupon.getMinOrderAmount());
		dto.setStartDate(coupon.getStartDate());
		dto.setEndDate(coupon.getEndDate());
		dto.setUsageLimit(coupon.getUsageLimit());
		dto.setUsagePerUser(coupon.getUsagePerUser());
		dto.setCreatedAt(coupon.getCreatedAt());
		dto.setStatus(coupon.getStatus());
		dto.setAssignToUsers(coupon.getAssignToUsers());
		dto.setAssignToProducts(coupon.getAssignToProducts());
		dto.setAssignToCategories(coupon.getAssignToCategories());
		return dto;
	}

	public static Coupon toEntity(CouponDTO dto) {
		Coupon coupon = new Coupon();
		coupon.setId(dto.getId());
		coupon.setCouponId(dto.getCouponId());
		coupon.setCode(dto.getCode());
		coupon.setDescription(dto.getDescription());
		coupon.setDiscountPercent(dto.getDiscountPercent());
		coupon.setDiscountAmount(dto.getDiscountAmount());
		coupon.setMinOrderAmount(dto.getMinOrderAmount());
		coupon.setStartDate(dto.getStartDate());
		coupon.setEndDate(dto.getEndDate());
		coupon.setUsageLimit(dto.getUsageLimit());
		coupon.setUsagePerUser(dto.getUsagePerUser());
		coupon.setCreatedAt(dto.getCreatedAt());
		coupon.setStatus(dto.getStatus());
		coupon.setAssignToUsers(dto.getAssignToUsers());
		coupon.setAssignToProducts(dto.getAssignToProducts());
		coupon.setAssignToCategories(dto.getAssignToCategories());
		return coupon;
	}
    
}