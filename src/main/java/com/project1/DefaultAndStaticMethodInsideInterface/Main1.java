package com.project1.DefaultAndStaticMethodInsideInterface;

public class Main1
{
	public static void main(String[] args)
	{
		PaymentService creditCard=new CreditCardPayment();
		PaymentService upi=new UpiPayment();

		creditCard.pay(10);
		upi.pay(10);
	}
}