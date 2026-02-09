package com.project1.BinaryOperator;

import java.util.function.BinaryOperator;

public class Main1
{
	public static void main(String[] args)
	{
		BinaryOperator<Double>maxSalary=(salary1,salary2)->salary1>salary2?salary1:salary2;

		double result=maxSalary.apply(50000.0,75000.0);
		System.out.println("Highest Salary is: "+result);
	}
}