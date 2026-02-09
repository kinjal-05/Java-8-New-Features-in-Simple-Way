package com.project1.DateAndTimeAPI;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main8
{
	public static void main(String[] args)
	{
		LocalDate today=LocalDate.now();
		DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String formattedDate=today.format(formatter);

		System.out.println("Formatted Date: "+formattedDate);
	}
}