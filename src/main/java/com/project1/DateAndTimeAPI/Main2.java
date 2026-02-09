package com.project1.DateAndTimeAPI;

import java.time.LocalTime;

public class Main2
{
	public static void main(String[] args)
	{
		LocalTime openingTime=LocalTime.of(9,30);
		LocalTime closingTime=LocalTime.of(18,0);

		System.out.println("Office Open Time is: "+openingTime);
		System.out.println("Office Close Time is: "+closingTime);
	}
}