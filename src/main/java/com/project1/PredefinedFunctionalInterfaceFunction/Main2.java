package com.project1.PredefinedFunctionalInterfaceFunction;

import java.util.function.Function;

public class Main2
{
	public static void main(String[] args)
	{
		String inputName=" Kinjal Mistry ";

		Function<String,String>trim=name->name.trim();
		Function<String,String>toLower=name->name.toLowerCase();
		Function<String,String>addPrefix=name->"user_"+name;
		Function<String,String>processWithAndThen=trim.andThen(toLower).andThen(addPrefix);

		String result=processWithAndThen.apply(inputName);
		System.out.println("User name is "+result);


		Function<String,String>processWithCompose=addPrefix.compose(toLower.compose(trim));
		String result1=processWithCompose.apply(inputName);
		System.out.println("User name is "+result1);
	}
}