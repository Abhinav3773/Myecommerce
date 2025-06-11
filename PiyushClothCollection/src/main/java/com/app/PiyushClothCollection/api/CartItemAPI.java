package com.app.PiyushClothCollection.api;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.PiyushClothCollection.dto.CartItemDTO;
import com.app.PiyushClothCollection.entity.CartItem;
import com.app.PiyushClothCollection.service.CartItemService;

@RestController
@RequestMapping("/cart-item")
public class CartItemAPI {

	@Autowired
    private CartItemService cartItemService;

    // Get all cart items for a user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<CartItemDTO>> getCartItemsByUser(@PathVariable String userId) throws IOException {
    	List<CartItemDTO> cartItemsList = cartItemService.getCartItemsByUser(userId);
        return new ResponseEntity<>(cartItemsList,HttpStatus.OK);
    }

    // Add an item to the cart
    @PostMapping("/add-to-cart")
    public ResponseEntity<CartItemDTO> addCartItem(@RequestBody CartItem cartItem) throws IOException {
    	return new ResponseEntity<>(cartItemService.addCartItem(cartItem),HttpStatus.CREATED);
    }

    // Update quantity of a cart item
    @PutMapping("/{id}")
    public ResponseEntity<CartItemDTO> updateCartItem(@PathVariable String id, @RequestBody CartItem cartItem) throws IOException{
    	return new ResponseEntity<>( cartItemService.updateCartItem(id, cartItem),HttpStatus.OK);
    }

    // Remove a cart item
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCartItem(@PathVariable String id) throws IOException{
        cartItemService.deleteCartItem(id);
        String successMessage = "Item removed successfully..";
        return new ResponseEntity<>(successMessage, HttpStatus.OK);
    }

    // Clear all cart items for a user
    @DeleteMapping("/user/{userId}")
    public ResponseEntity<String> clearCartByUserId(@PathVariable String userId) throws IOException{
        cartItemService.clearCartByUserId(userId);
        String successMessage = "Cart Item removed successfully..";
        return new ResponseEntity<>(successMessage, HttpStatus.OK);
    }

}
