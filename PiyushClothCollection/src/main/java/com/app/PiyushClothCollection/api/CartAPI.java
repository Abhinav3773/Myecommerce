package com.app.PiyushClothCollection.api;

import java.io.IOException;
import java.util.List;

import com.app.PiyushClothCollection.dto.CartDTO;
import com.app.PiyushClothCollection.entity.Cart;
import com.app.PiyushClothCollection.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.app.PiyushClothCollection.dto.CartItemDTO;
import com.app.PiyushClothCollection.entity.CartItem;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/cart")
public class CartAPI {

	@Autowired
    private CartService cartService;

    @GetMapping("/{userId}")
    public ResponseEntity<Cart> getCartByUserId(@PathVariable String userId) throws IOException{
        return ResponseEntity.ok(cartService.getCartByUserId(userId));
    }

    @PostMapping("/{userId}/items")
    public ResponseEntity<Cart> addItemToCart(@PathVariable String userId, @RequestBody CartItem item) throws IOException{
        return ResponseEntity.ok(cartService.addItemToCart(userId, item));
    }

    @PutMapping("/{userId}/items/{variantId}")
    public ResponseEntity<Cart> updateItemQuantity(@PathVariable String userId,
                                                   @PathVariable String variantId,
                                                   @RequestBody CartItem item) throws IOException{
        return ResponseEntity.ok(cartService.updateItemQuantity(userId, variantId, item.getQuantity()));
    }

    @DeleteMapping("/{userId}/items/{variantId}")
    public ResponseEntity<Cart> removeItemFromCart(@PathVariable String userId,
                                                   @PathVariable String variantId) throws IOException{
        return ResponseEntity.ok(cartService.removeItemFromCart(userId, variantId));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> clearCart(@PathVariable String userId) throws IOException{
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{userId}/total")
    public ResponseEntity<Double> getTotalPrice(@PathVariable String userId) throws IOException{
        return ResponseEntity.ok(cartService.getTotalPrice(userId));
    }

}
