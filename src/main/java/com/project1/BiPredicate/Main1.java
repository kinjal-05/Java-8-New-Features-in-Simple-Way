package com.project1.BiPredicate;

import java.util.function.BiPredicate;

public class Main1
{
	public static void main(String[] args)
	{
		String Correctusername="admin";
		String Correctpassword="admin123";

		BiPredicate<String,String>loginValidator=(username,password)->username.equals(Correctusername) && password.equals(Correctpassword);

		System.out.println("Login 1: "+loginValidator.test("admin","admin123"));
		System.out.println("Login 2: "+loginValidator.test("admin","wrongpassword"));
	}
}