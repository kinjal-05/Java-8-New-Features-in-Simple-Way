package com.project1.PredefinedFunctionalInterfaceConsumer;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Main1
{
	public static void main(String[] args)
	{
		List<User>users= Arrays.asList(
				new User("pratik","pratik@gmail.com"),
				new User("kinjal","kinjal@gmail.com"),
				new User("dipika","dipika@gmail.com"),
				new User("bhavesh","bhavesh@gmail.com")
		);

		Consumer<User>sendNotification=user-> System.out.println("Emial sent to "+user.name+" at "+user.email);
		users.forEach(sendNotification);
	}
}