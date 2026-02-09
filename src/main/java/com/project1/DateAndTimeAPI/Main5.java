package com.project1.DateAndTimeAPI;


import java.time.LocalDate;
import java.time.Period;

public class Main5
{
	public static void main(String[] args)
	{
		LocalDate startDate=LocalDate.of(2020,1,1);
		LocalDate toDay=LocalDate.now();

		Period period=Period.between(startDate,toDay);
		System.out.println("Subscription Duration: "+period.getYears()+" Years "+period.getMonths()+" months "+period.getDays()+" days ");
	}
}