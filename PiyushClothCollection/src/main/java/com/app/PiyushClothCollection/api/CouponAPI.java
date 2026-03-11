package com.app.PiyushClothCollection.api;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import com.app.PiyushClothCollection.dto.CouponDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.app.PiyushClothCollection.entity.Coupon;
import com.app.PiyushClothCollection.service.CouponService;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/coupon")
public class CouponAPI {
	
	 @Autowired
	    private CouponService couponService;

	/**
	 * Get a list of all coupons.
	 * @return List of CouponDTO
	 */
	@GetMapping("/all")
	public ResponseEntity<List<CouponDTO>> getAllCoupons() throws IOException {
		return ResponseEntity.ok(couponService.getAllCoupons());
	}

	/**
	 * Get a coupon by its ID.
	 * @param couponId The coupon's database ID
	 * @return CouponDTO if found, 404 otherwise
	 */
	@GetMapping("/{couponId}")
	public ResponseEntity<CouponDTO> getCouponByCouponId(@PathVariable String couponId) throws IOException {
		CouponDTO coupon = couponService.getCouponByCouponId(couponId);
		if (coupon == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(coupon);
	}

	/**
	 * Add a new coupon.
	 * @param couponDTO The coupon data
	 * @return The created Coupon entity
	 */
	@PostMapping("/add")
	public ResponseEntity<Coupon> createCoupon(@RequestBody CouponDTO couponDTO) throws IOException {
		return ResponseEntity.ok(couponService.createCoupon(couponDTO));
	}

	/**
	 * Update an existing coupon by ID.
	 * @param id The coupon's database ID
	 * @param couponDTO The updated coupon data
	 * @return The updated Coupon entity, 404 if not found
	 */
	@PutMapping("/{couponId}")
	public ResponseEntity<Coupon> updateCoupon(@PathVariable String couponId, @RequestBody CouponDTO couponDTO) throws IOException {
		Coupon updated = couponService.updateCoupon(couponId, couponDTO);
		if (updated == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(updated);
	}

	/**
	 * Delete a coupon by ID.
	 * @param id The coupon's database ID
	 * @return 204 No Content if deleted, 404 if not found
	 */
	@DeleteMapping("/{couponId}")
	public ResponseEntity<Void> deleteCoupon(@PathVariable String couponId) throws IOException {
		boolean deleted = couponService.deleteCoupon(couponId);
		if (!deleted) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.noContent().build();
	}

	/**
	 * Search coupons by code.
	 * @param code The coupon code to search for
	 * @return List of matching CouponDTO
	 */
	@GetMapping("/search")
	public ResponseEntity<List<CouponDTO>> searchCouponsByCode(@RequestParam String code) throws IOException {
		return ResponseEntity.ok(couponService.searchCouponsByCode(code));
	}

	/**
	 * Validate a coupon for a given order amount.
	 * @param code The coupon code
	 * @param orderAmount The order amount to validate against
	 * @return CouponDTO if valid, 400 if invalid
	 */
	@GetMapping("/validate")
	public ResponseEntity<CouponDTO> validateCoupon(
			@RequestParam String code,
			@RequestParam BigDecimal orderAmount) throws IOException {
		CouponDTO coupon = couponService.validateCoupon(code, orderAmount);
		if (coupon == null) {
			return ResponseEntity.badRequest().build();
		}
		return ResponseEntity.ok(coupon);
	}

}
