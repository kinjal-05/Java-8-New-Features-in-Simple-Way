package com.project1.AbstractClass;

abstract class Employee
{
	String name;

	Employee(String name)
	{
		this.name=name;
	}

	abstract double calculateSalary();

	void displayName()
	{
		System.out.println("Employee Name is "+name);
	}
}