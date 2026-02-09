package com.project1.AbstractClass;

public class Main1
{
	public static void main(String[] args)
	{
		Employee e1=new FullTimeEmployee("Pratik",42000);
		Employee e2=new Freelancer("Kinjal",12,5000);

		e1.displayName();
		System.out.println("Salary is "+e1.calculateSalary());

		e2.displayName();
		System.out.println("Salary is "+e2.calculateSalary());
	}
}