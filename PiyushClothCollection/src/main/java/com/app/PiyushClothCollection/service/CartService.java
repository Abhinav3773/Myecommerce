package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.util.List;

import com.app.PiyushClothCollection.dto.CartDTO;
import com.app.PiyushClothCollection.dto.CartItemDTO;
import com.app.PiyushClothCollection.entity.Cart;
import com.app.PiyushClothCollection.entity.CartItem;

public interface CartService {

	public Cart getCartByUserId(String userId) throws IOException;

	public Cart addItemToCart(String userId, CartItem item) throws IOException;

	public Cart updateItemQuantity(String userId, String variantId, int quantity) throws IOException;

	public Cart removeItemFromCart(String userId, String variantId) throws IOException;

	public void clearCart(String userId) throws IOException;

	public double getTotalPrice(String userId) throws IOException;

	public double calculateTotal(List<CartItem> items) throws IOException;

}
