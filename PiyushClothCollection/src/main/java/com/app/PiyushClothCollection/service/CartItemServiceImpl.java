package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.PiyushClothCollection.dto.CartItemDTO;
import com.app.PiyushClothCollection.entity.CartItem;
import com.app.PiyushClothCollection.repository.CartItemRepository;

@Service
@Transactional
public class CartItemServiceImpl implements CartItemService{
	
	@Autowired
    private CartItemRepository cartItemRepository;

	@Override
	public List<CartItemDTO> getCartItemsByUser(String userId) throws IOException {
		List<CartItem> cartItemsList = cartItemRepository.findByUserId(userId);
		List<CartItemDTO> cartItemDTOList = new ArrayList<>();
		cartItemsList.forEach(item ->{
			CartItemDTO cartItemDTO = CartItemDTO.fromEntity(item);
			cartItemDTOList.add(cartItemDTO);
		});
		return cartItemDTOList;
	}
		 

	@Override
	public CartItemDTO addCartItem(CartItem cartItem) throws IOException {
		 Optional<CartItem> existing = cartItemRepository.findByUserIdAndProductIdAndVariantId(
	                cartItem.getUserId(), cartItem.getProductId(), cartItem.getVariantId());
	        if (existing.isPresent()) {
	            // If exists, just update the quantity
	            CartItem item = existing.get();
	            item.setQuantity(item.getQuantity() + cartItem.getQuantity());
	            cartItemRepository.save(item);
	            return CartItemDTO.fromEntity(item);
	        }
	        cartItem.setAddedAt(Instant.now().toString());
	        cartItemRepository.save(cartItem);
	        CartItemDTO cartItemDTO = CartItemDTO.fromEntity(cartItem);
	        return cartItemDTO;
	}

	@Override
	public CartItemDTO updateCartItem(String id, CartItem cartItem) throws IOException {
		 CartItem existing = cartItemRepository.findById(id)
	                .orElseThrow(() -> new IOException("Cart item not found"));
	        existing.setQuantity(cartItem.getQuantity());
	        // Optionally update other fields if needed
	        cartItemRepository.save(existing);
	        return CartItemDTO.fromEntity(existing);
	}

	@Override
	public void deleteCartItem(String id) throws IOException {
		 if (!cartItemRepository.existsById(id)) {
	            throw new IOException("Cart item not found");
	        }
	        cartItemRepository.deleteById(id);
	}

	@Override
	public void clearCartByUserId(String userId) throws IOException {
		 List<CartItem> items = cartItemRepository.findByUserId(userId);
	        cartItemRepository.deleteAll(items);
	}

	
}
