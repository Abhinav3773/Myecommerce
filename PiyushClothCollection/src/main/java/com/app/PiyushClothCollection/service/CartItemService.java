package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.util.List;

import com.app.PiyushClothCollection.dto.CartItemDTO;
import com.app.PiyushClothCollection.entity.CartItem;

public interface CartItemService {
	
	public List<CartItemDTO> getCartItemsByUser(String userId) throws IOException;
	
	public CartItemDTO addCartItem( CartItem cartItem) throws IOException;
	
	public CartItemDTO updateCartItem( String id,  CartItem cartItem) throws IOException;
	
	public void deleteCartItem( String id) throws IOException;
	
	public void clearCartByUserId( String userId) throws IOException;

}
