package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import com.app.PiyushClothCollection.dto.CartDTO;
import com.app.PiyushClothCollection.entity.Cart;
import com.app.PiyushClothCollection.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.PiyushClothCollection.dto.CartItemDTO;
import com.app.PiyushClothCollection.entity.CartItem;

@Service
@Transactional
public class CartServiceImpl implements CartService{
	
	@Autowired
    private CartRepository cartRepository;

	@Override
	public Cart getCartByUserId(String userId) throws IOException{
		return cartRepository.findByUserId(userId).orElseGet(() -> {
			Cart cart = new Cart();
			cart.setUserId(userId);
			cart.setItems(new ArrayList<>());
			cart.setTotalPrice(0.0);
			cart.setCreatedAt(Instant.now().toString());
			cart.setUpdatedAt(Instant.now().toString());
			return cartRepository.save(cart);
		});
	}

	@Override
	public Cart addItemToCart(String userId, CartItem item) throws IOException{
		Cart cart = getCartByUserId(userId);
		boolean itemExists = false;

		for (CartItem ci : cart.getItems()) {
			if (ci.getVariantId().equals(item.getVariantId())) {
				ci.setQuantity(ci.getQuantity() + item.getQuantity());
				ci.setTotalPrice(ci.getQuantity() * ci.getPricePerUnit());
				itemExists = true;
				break;
			}
		}

		if (!itemExists) {
			item.setTotalPrice(item.getQuantity() * item.getPricePerUnit());
			cart.getItems().add(item);
		}

		cart.setTotalPrice(calculateTotal(cart.getItems()));
		cart.setUpdatedAt(Instant.now().toString());
		return cartRepository.save(cart);
	}

	@Override
	public Cart updateItemQuantity(String userId, String variantId, int quantity) throws IOException{
		Cart cart = getCartByUserId(userId);
		for (CartItem item : cart.getItems()) {
			if (item.getVariantId().equals(variantId)) {
				item.setQuantity(quantity);
				item.setTotalPrice(quantity * item.getPricePerUnit());
				break;
			}
		}
		cart.setTotalPrice(calculateTotal(cart.getItems()));
		cart.setUpdatedAt(Instant.now().toString());
		return cartRepository.save(cart);
	}

	@Override
	public Cart removeItemFromCart(String userId, String variantId) throws IOException{
		Cart cart = getCartByUserId(userId);
		cart.getItems().removeIf(item -> item.getVariantId().equals(variantId));
		cart.setTotalPrice(calculateTotal(cart.getItems()));
		cart.setUpdatedAt(Instant.now().toString());
		return cartRepository.save(cart);
	}

	@Override
	public void clearCart(String userId) throws IOException{
		Cart cart = getCartByUserId(userId);
		cart.setItems(new ArrayList<>());
		cart.setTotalPrice(0.0);
		cart.setUpdatedAt(Instant.now().toString());
		cartRepository.save(cart);
	}

	@Override
	public double getTotalPrice(String userId) throws IOException{
		Cart cart = getCartByUserId(userId);
		return calculateTotal(cart.getItems());
	}

	@Override
	public double calculateTotal(List<CartItem> items) throws IOException{
		return items.stream()
				.mapToDouble(CartItem::getTotalPrice)
				.sum();
	}

	
}
