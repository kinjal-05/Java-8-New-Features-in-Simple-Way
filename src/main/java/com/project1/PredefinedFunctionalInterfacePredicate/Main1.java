package com.project1.PredefinedFunctionalInterfacePredicate;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Main1
{
	public static void main(String[] args)
	{
		List<Person>people= Arrays.asList(
				new Person("Pratik",17),
				new Person("Kinjal",20),
				new Person("Dipika",44),
				new Person("Bhavesh",46)
		);

		Predicate<Person> isEligibleVoter=person -> person.age>=18;

		System.out.println("Eligible Voters: ");
		for(Person p:people)
		{
			if(isEligibleVoter.test(p))
			{
				System.out.println(p);
			}
		}

		System.out.println("List Of Eligible Person Using Stream: ");
		people.stream().filter(person->person.age>=18).forEach(System.out::println);
	}
}