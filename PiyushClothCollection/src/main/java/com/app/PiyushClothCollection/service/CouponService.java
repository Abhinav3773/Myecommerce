package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import com.app.PiyushClothCollection.dto.CouponDTO;
import com.app.PiyushClothCollection.entity.Coupon;

public interface CouponService {

	public List<CouponDTO> getAllCoupons() throws IOException;

	public CouponDTO getCouponByCouponId(String couponId) throws IOException;

	public Coupon createCoupon(CouponDTO couponDTO) throws IOException;

	public Coupon updateCoupon(String couponId, CouponDTO couponDTO) throws IOException;

	public boolean deleteCoupon(String couponId) throws IOException;

	public List<CouponDTO> searchCouponsByCode(String code) throws IOException;

	public CouponDTO validateCoupon(String code, BigDecimal orderAmount) throws IOException;

}
