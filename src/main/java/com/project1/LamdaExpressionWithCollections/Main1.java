package com.project1.LamdaExpressionWithCollections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main1
{
	public static void main(String[] args)
	{
		List<String> shoppingList=new ArrayList<>();
		shoppingList.add("Milk");
		shoppingList.add("Bread");
		shoppingList.add("Milk");
		shoppingList.add("Eggs");
		System.out.println("Shopping List "+shoppingList);


		Set<String> shoppingList1=new HashSet<>();
		shoppingList1.add("Milk");
		shoppingList1.add("Bread");
		shoppingList1.add("Milk");
		shoppingList1.add("Eggs");
		System.out.println("Shopping Set "+shoppingList1);
	}
}