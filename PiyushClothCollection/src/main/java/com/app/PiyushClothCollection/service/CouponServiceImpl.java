package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.app.PiyushClothCollection.dto.CouponDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.PiyushClothCollection.entity.Coupon;
import com.app.PiyushClothCollection.repository.CouponRepository;

@Service
@Transactional
public class CouponServiceImpl implements CouponService{
	
	@Autowired
	private CouponRepository couponRepository;

    @Override
    public List<CouponDTO> getAllCoupons() throws IOException {
        List<Coupon> coupons = couponRepository.findAll();
        List<CouponDTO> couponDTOs = new ArrayList<>();
        coupons.forEach(coupon -> {
            CouponDTO couponDTO = CouponDTO.fromEntity(coupon);
            couponDTOs.add(couponDTO);
        });
        return couponDTOs;
    }

    @Override
    public CouponDTO getCouponByCouponId(String couponId) throws IOException {
        Coupon coupon = couponRepository.findByCouponId(couponId).orElseThrow(()-> new IOException("Coupon not found"));
        return CouponDTO.fromEntity(coupon);
    }

    @Override
    public Coupon createCoupon(CouponDTO couponDTO) throws IOException {
        if (couponRepository.findByCouponId(couponDTO.getCouponId()).isPresent()) {
            throw new IOException("Coupon with this couponId already exists");
        }
        // Check if code already exists
        if (couponRepository.findByCode(couponDTO.getCode()).isPresent()) {
            throw new IOException("Coupon with this code already exists");
        }

        Coupon coupon = new Coupon();
        coupon = CouponDTO.toEntity(couponDTO);
        return couponRepository.save(coupon);
    }

    @Override
    public Coupon updateCoupon(String couponId, CouponDTO dto) throws IOException {
        Coupon coupon = couponRepository.findByCouponId(couponId).orElseThrow(()-> new IOException("Coupon not found"));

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

        return couponRepository.save(coupon);
    }

    @Override
    public boolean deleteCoupon(String couponId) throws IOException {
        Optional<Coupon> existing = couponRepository.findByCouponId(couponId);
        if (existing.isEmpty()) {
            return false;
        }
        couponRepository.delete(existing.get());
        return true;
    }

    @Override
    public List<CouponDTO> searchCouponsByCode(String code) throws IOException {
        List<Coupon> coupons = couponRepository.findByCodeContainingIgnoreCase(code);
        List<CouponDTO> couponDTOs = new ArrayList<>();
        coupons.forEach(coupon -> {
            CouponDTO couponDTO = CouponDTO.fromEntity(coupon);
            couponDTOs.add(couponDTO);
        });
        return couponDTOs;
    }

    @Override
    public CouponDTO validateCoupon(String code, BigDecimal orderAmount) throws IOException {
        Coupon coupon = couponRepository.findByCode(code).orElseThrow(()-> new IOException("Coupon Not Found"));

        if (coupon.getMinOrderAmount() != null && orderAmount.compareTo(coupon.getMinOrderAmount()) < 0) {
            return null;
        }
        return CouponDTO.fromEntity(coupon);
    }
}
