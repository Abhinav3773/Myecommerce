package com.app.PiyushClothCollection.api;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.PiyushClothCollection.dto.AddressDTO;
import com.app.PiyushClothCollection.entity.Address;
import com.app.PiyushClothCollection.service.AddressService;

@RestController
@RequestMapping("/address")
public class AddressAPI {

    @Autowired
    private AddressService addressService;
//new comment by dhanashri
    // Get all addresses for a user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Address>> getAddressesByUserId(@PathVariable String userId) throws IOException{
        return ResponseEntity.ok(addressService.getAddressesByUserId(userId));
    }

    // Get address by addressId
    @GetMapping("/{addressId}")
    public ResponseEntity<Address> getAddressByAddressId(@PathVariable String addressId) throws IOException{
        return ResponseEntity.ok(addressService.getAddressByAddressId(addressId));
    }

    // Add a new address
    @PostMapping("/add-address")
    public ResponseEntity<Address> addAddress(@RequestBody AddressDTO addressDTO) throws IOException{
        return ResponseEntity.ok(addressService.addAddress(addressDTO));
    }

    // Update an address
    @PutMapping("/{addressId}")
    public ResponseEntity<Address> updateAddress(@PathVariable String addressId, @RequestBody AddressDTO addressDTO) throws IOException{
        return ResponseEntity.ok(addressService.updateAddress(addressId, addressDTO));
    }

    // Delete an address
    @DeleteMapping("/{addressId}")
    public ResponseEntity<Void> deleteAddress(@PathVariable String addressId) throws IOException{
        addressService.deleteAddress(addressId);
        return ResponseEntity.noContent().build();
    }
}
