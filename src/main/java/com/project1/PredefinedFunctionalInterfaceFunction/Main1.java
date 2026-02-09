package com.project1.PredefinedFunctionalInterfaceFunction;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Main1
{
	public static void main(String[] args)
	{
		List<String> usernames= Arrays.asList("kinjal","bhavesh","dipika","pratik");
		System.out.println("Formated UserName: ");
		Function<String,String>UpperCase=name->name.toUpperCase();

		for(String name:usernames)
		{
			String FormatedUserName=UpperCase.apply(name);
			System.out.println(FormatedUserName);
		}

		System.out.println("All UserName Using Stream: ");
		usernames.stream().map(name->name.toUpperCase()).forEach(System.out::println);
	}
}