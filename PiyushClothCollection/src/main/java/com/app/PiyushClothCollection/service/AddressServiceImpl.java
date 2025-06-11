package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.time.Instant;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.PiyushClothCollection.dto.AddressDTO;
import com.app.PiyushClothCollection.entity.Address;
import com.app.PiyushClothCollection.repository.AddressRepository;

@Service
@Transactional
public class AddressServiceImpl implements AddressService{

	@Autowired
    private AddressRepository addressRepository;

    @Override
    public List<Address> getAddressesByUserId(String userId) throws IOException {
        return addressRepository.findByUserId(userId);
    }

    @Override
    public Address getAddressByAddressId(String addressId) throws IOException {
        return addressRepository.findByAddressId(addressId)
                .orElseThrow(() -> new IOException("Address not found"));
    }

    @Override
    public Address addAddress(AddressDTO addressDTO) throws IOException {
    	Address address = AddressDTO.toEntity(addressDTO);
        address.setCreatedAt(Instant.now().toString());
        return addressRepository.save(address);
    }

    @Override
    public Address updateAddress(String addressId, AddressDTO addressDTO) throws IOException {
        Address existing = addressRepository.findByAddressId(addressId)
                .orElseThrow(() -> new IOException("Address not found"));
        // Update fields
        existing.setPrimaryPhone(addressDTO.getPrimaryPhone());
        existing.setSecondaryPhone(addressDTO.getSecondaryPhone());
        existing.setEmail(addressDTO.getEmail());
        existing.setLine1(addressDTO.getLine1());
        existing.setLine2(addressDTO.getLine2());
        existing.setCity(addressDTO.getCity());
        existing.setState(addressDTO.getState());
        existing.setZip(addressDTO.getZip());
        existing.setCountry(addressDTO.getCountry());
        // Optionally update createdAt if needed
        return addressRepository.save(existing);
    }

    @Override
    public void deleteAddress(String addressId) throws IOException {
        Address existing = addressRepository.findByAddressId(addressId)
                .orElseThrow(() -> new IOException("Address not found"));
        addressRepository.delete(existing);
    }

}
