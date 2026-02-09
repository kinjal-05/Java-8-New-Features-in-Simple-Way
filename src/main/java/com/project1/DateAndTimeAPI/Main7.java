package com.project1.DateAndTimeAPI;

import java.time.LocalDate;

public class Main7
{
	public static void main(String[] args)
	{
		LocalDate toDay=LocalDate.now();
		System.out.println("Today is: "+toDay.getDayOfWeek());
		System.out.println("Month is: "+toDay.getMonth());
	}
}