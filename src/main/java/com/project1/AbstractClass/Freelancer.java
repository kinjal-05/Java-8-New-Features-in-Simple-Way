package com.project1.AbstractClass;

public class Freelancer extends Employee
{
	int hoursWorked;
	double hourlyRate;

	Freelancer(String name,int hoursWorked,double hourlyRate)
	{
		super(name);
		this.hoursWorked=hoursWorked;
		this.hourlyRate=hourlyRate;
	}

	@Override
	double calculateSalary()
	{
		return hoursWorked*hourlyRate;
	}
}
