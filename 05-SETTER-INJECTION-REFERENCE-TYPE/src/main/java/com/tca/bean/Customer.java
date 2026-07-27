package com.tca.bean;

import java.util.List;

import org.springframework.core.annotation.Order;

public class Customer 
{
	private int customerId;
	private String customerName;
	
	private Address address;     	// dependency Object
		
	public void setCustomerId(int customerId) 
	{
		this.customerId = customerId;
	}

	public void setCustomerName(String customerName) 
	{
		this.customerName = customerName;
	}

	public void setAddress(Address address) 
	{
		this.address = address;
	}

	public int getCustomerId() 
	{
		return customerId;
	}

	public String getCustomerName() 
	{
		return customerName;
	}

	
	public Address getAddress() 
	{
		return address;
	}
	
}
