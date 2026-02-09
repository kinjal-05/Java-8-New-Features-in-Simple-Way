package com.project1.DateAndTimeAPI;

import java.time.LocalDate;

public class Main1
{
	public static void main(String[] args)
	{
		LocalDate dob=LocalDate.of(2005,5,12);
		System.out.println("Date of Birth is "+dob);

		LocalDate today=LocalDate.now();
		System.out.println("Today: "+today);
	}
}