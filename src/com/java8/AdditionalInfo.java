package com.java8;


public class AdditionalInfo {
	 private String address;
	private String phoneNumber;
	
	// Constructor
	public AdditionalInfo(String address, String phoneNumber) {
		this.address = address;
		this.phoneNumber = phoneNumber;
	}
	
	// Getters
	public String getAddress() {
		return address;
	}
	
	public String getPhoneNumber() {
		return phoneNumber;
	}
	
	// toString for printing
	@Override
	public String toString() {
		return "Address: " + address + ", Phone Number: " + phoneNumber;
	}

}
