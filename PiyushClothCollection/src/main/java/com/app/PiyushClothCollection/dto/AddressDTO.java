package com.app.PiyushClothCollection.dto;

import com.app.PiyushClothCollection.entity.Address;

public class AddressDTO {
	
	private String id; 

    private String addressId; 

    private String userId; 
    
    private String primaryPhone;
    
    private String secondaryPhone;
    
    private String email;

    private String line1;

    private String line2; 

    private String city;

    private String state;

    private String zip;

    private String country;

    private String createdAt;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getAddressId() {
		return addressId;
	}

	public void setAddressId(String addressId) {
		this.addressId = addressId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getLine1() {
		return line1;
	}

	public void setLine1(String line1) {
		this.line1 = line1;
	}

	public String getLine2() {
		return line2;
	}

	public void setLine2(String line2) {
		this.line2 = line2;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getZip() {
		return zip;
	}

	public void setZip(String zip) {
		this.zip = zip;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

	public String getPrimaryPhone() {
		return primaryPhone;
	}

	public void setPrimaryPhone(String primaryPhone) {
		this.primaryPhone = primaryPhone;
	}

	public String getSecondaryPhone() {
		return secondaryPhone;
	}

	public void setSecondaryPhone(String secondaryPhone) {
		this.secondaryPhone = secondaryPhone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	public static AddressDTO fromEntity(Address address) {
		AddressDTO addressDTO = new AddressDTO();
		addressDTO.setAddressId(address.getAddressId());
		addressDTO.setCity(address.getCity());
		addressDTO.setCountry(address.getCountry());
		addressDTO.setCreatedAt(address.getCreatedAt());
		addressDTO.setEmail(address.getEmail());
		addressDTO.setId(address.getId());
		addressDTO.setLine1(address.getLine1());
		addressDTO.setLine2(address.getLine2());
		addressDTO.setPrimaryPhone(address.getPrimaryPhone());
		addressDTO.setSecondaryPhone(address.getSecondaryPhone());
		addressDTO.setState(address.getState());
		addressDTO.setUserId(address.getUserId());
		addressDTO.setZip(address.getZip());
		return addressDTO;
	}
	
	public static Address toEntity(AddressDTO addressDTO) {
		Address address = new Address();
		address.setAddressId(addressDTO.getAddressId());
		address.setCity(addressDTO.getCity());
		address.setCountry(addressDTO.getCountry());
		address.setCreatedAt(addressDTO.getCreatedAt());
		address.setEmail(addressDTO.getEmail());
		address.setId(null);
		address.setLine1(addressDTO.getLine1());
		address.setLine2(addressDTO.getLine2());
		address.setPrimaryPhone(addressDTO.getPrimaryPhone());
		address.setSecondaryPhone(addressDTO.getSecondaryPhone());
		address.setState(addressDTO.getState());
		address.setUserId(addressDTO.getUserId());
		address.setZip(addressDTO.getZip());
		
		return address;
	}
}
