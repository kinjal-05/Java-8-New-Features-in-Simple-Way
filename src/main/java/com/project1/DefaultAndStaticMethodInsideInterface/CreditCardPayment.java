package com.project1.DefaultAndStaticMethodInsideInterface;


public class CreditCardPayment implements PaymentService
{
	@Override
	public void pay(double amount)
	{
		if(PaymentService.validateAmount(amount))
		{
			System.out.println("Pait "+amount+" using credit card");
			generateReceipt(amount);
		}
		else
		{
			System.out.println("Invalid Payment Amount");
		}
	}
}