package com.project1.UnaryOperator;

import java.util.function.UnaryOperator;

public class Main1
{
	public static void main(String[] args)
	{
		UnaryOperator<Double>applyDiscount=price->price-(price*0.10);
		double originalPrice=2500.0;
		double finalPrice=applyDiscount.apply(originalPrice);

		System.out.println("Original Price is: "+originalPrice);
		System.out.println("Final Price is: "+finalPrice);
	}
}