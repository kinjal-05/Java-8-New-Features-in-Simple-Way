package com.project1.ConstructorRefrence;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Main1
{
	public static void main(String[] args)
	{
		List<String>names= Arrays.asList("Kinjal","Pratik","Dipika","Bhavesh");
		Function<String,User>userCreator=User::new;
		List<User>users=new ArrayList<>();

		for(String name:names)
		{
			users.add(userCreator.apply(name));
		}
		System.out.println(users);
	}
}