package com.project1.DefaultAndStaticMethodInsideInterface;


public class UpiPayment implements PaymentService
{
	@Override
	public void pay(double amount)
	{
		if(PaymentService.validateAmount(amount))
		{
			System.out.println("Paid "+amount+" using UPI");
			generateReceipt(amount);
		}
		else
		{
			System.out.println("Invalid Payment Method");
		}
	}
}