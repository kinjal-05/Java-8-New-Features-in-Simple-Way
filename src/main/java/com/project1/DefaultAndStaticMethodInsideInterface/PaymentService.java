package com.project1.DefaultAndStaticMethodInsideInterface;

public interface PaymentService
{
	void pay(double amount);

	default void generateReceipt(double amount)
	{
		System.out.println("Payment of "+amount+" Sucessfully");
	}

	static boolean validateAmount(double amount)
	{
		return amount>0;
	}
}