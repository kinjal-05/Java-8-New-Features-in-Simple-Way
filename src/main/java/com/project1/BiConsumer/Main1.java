package com.project1.BiConsumer;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class Main1
{
	public static void main(String[] args)
	{
		Map<String,Integer> studentMarks=new HashMap<>();
		BiConsumer<String,Integer>addMarks=(name,marks)->studentMarks.put(name,marks);

		addMarks.accept("Kinjal",99);
		addMarks.accept("Pratik",100);

		System.out.println(studentMarks);


		BiConsumer<String, Integer>print=(name,marks)-> System.out.println(name+" scored "+marks);

		BiConsumer<String,Integer>checkPass=(name,marks)-> System.out.println(marks>=40?"Status: Pass":"Status: Fail");

		BiConsumer<String,Integer>resultProcess=print.andThen(checkPass);
		resultProcess.accept("Pratik",100);
		resultProcess.accept("Kinjal",30);
	}
}