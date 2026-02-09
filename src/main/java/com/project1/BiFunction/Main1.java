package com.project1.BiFunction;

import java.util.function.BiFunction;

public class Main1
{
	public static void main(String[] args)
	{
		BiFunction<Double,Double,Double>calculateSalary=(baseSalary,bonus)->baseSalary+bonus;

		double finalSalary=calculateSalary.apply(50000.0,10000.0);
		System.out.println("Final Salary is: "+finalSalary);
	}
}