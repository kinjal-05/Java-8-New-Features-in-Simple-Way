package com.project1.Stream;

public class Order
{
	String customerName;
	double amount;
	String status;

	Order(String customerName,double amount,String status)
	{
		this.customerName=customerName;
		this.amount=amount;
		this.status=status;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}