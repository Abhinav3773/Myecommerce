package com.app.PiyushClothCollection.service;

import java.io.IOException;
import java.util.List;

import com.app.PiyushClothCollection.dto.AddressDTO;
import com.app.PiyushClothCollection.entity.Address;

public interface AddressService {
	
	public List<Address> getAddressesByUserId( String userId) throws IOException;
	
	public Address getAddressByAddressId( String addressId) throws IOException;
	
	public Address addAddress(AddressDTO addressDTO) throws IOException;
	
	public Address updateAddress( String addressId, AddressDTO addressDTO) throws IOException;
	
	public void deleteAddress(String addressId) throws IOException;

}
