package com.project1.AbstractClass;

public class FullTimeEmployee extends Employee {
	double monthlySalary;

	FullTimeEmployee(String name, double monthlySalary) {
		super(name);
		this.monthlySalary = monthlySalary;
	}

	@Override
	double calculateSalary()
	{
		return monthlySalary;
	}
}