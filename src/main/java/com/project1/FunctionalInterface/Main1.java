package com.project1.FunctionalInterface;

public class Main1
{
	public static void main(String[] args)
	{
		PaymentMethod creditCardPayment=amount-> System.out.println("Pay "+ amount+" Using Credit Card");
		PaymentMethod upiPayment=amount-> System.out.println("Pay "+amount+" Using Upi");
		PaymentMethod paypalPayment=amount-> System.out.println("Pay "+amount+" Using Paypal");
		creditCardPayment.pay(1000);
		upiPayment.pay(2000);
		paypalPayment.pay(3000);
	}
}