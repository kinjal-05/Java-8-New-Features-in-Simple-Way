package com.project1.DateAndTimeAPI;
import java.time.Duration;
import java.time.LocalTime;

public class Main6
{
	public static void main(String[] args)
	{
		LocalTime start=LocalTime.of(10,0);
		LocalTime end=LocalTime.of(12,30);

		Duration duration=Duration.between(start,end);
		System.out.println("Session Duration: "+duration.toMinutes()+" minutes");
	}
}