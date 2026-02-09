package com.project1.PredefinedFunctionalInterfaceSupplier;

import java.util.Random;
import java.util.function.Supplier;

public class Main1
{
	public static void main(String[] args)
	{
		Supplier<Integer>otpSupplier=()->{
			Random random=new Random();
			return 100000+ random.nextInt(900000);
		};

		System.out.println("Generated Otp: "+otpSupplier.get());
		System.out.println("Generated Otp: "+otpSupplier.get());
	}
}