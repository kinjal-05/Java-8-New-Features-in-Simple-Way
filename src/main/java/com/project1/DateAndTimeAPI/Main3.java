package com.project1.DateAndTimeAPI;

import java.time.LocalDateTime;

public class Main3
{
	public static void main(String[] args)
	{
		LocalDateTime orderTime=LocalDateTime.now();
		System.out.println("Order Place At: "+orderTime);
	}
}