package com.project1.LamdaExpressions;

import java.util.Arrays;
import java.util.List;

public class Main1
{
	public static void main(String[] args)
	{
		List<Integer> numbers= Arrays.asList(1,2,3,4,5);
		numbers.sort((a,b)->a-b);
		System.out.println("Sorted Numbers: "+numbers);
		List<String> fruits=Arrays.asList("Apple","Banana","Orange","Graps");
		fruits.forEach(fruit-> System.out.println(fruit));
	}
}