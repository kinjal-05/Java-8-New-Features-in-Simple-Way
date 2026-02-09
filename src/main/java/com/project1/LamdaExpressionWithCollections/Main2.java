package com.project1.LamdaExpressionWithCollections;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class Main2
{
	public static void main(String[] args)
	{
		Map<String,Integer> scores=new HashMap<>();
		scores.put("Alice",90);
		scores.put("Bob",85);
		scores.put("Pratik",100);
		System.out.println("HashMap: "+scores);

		Map<String,String>pages=new LinkedHashMap<>();
		pages.put("Home","/home");
		pages.put("Profile","/profile");
		pages.put("Cart","/cart");
		System.out.println("LinkedHashMap: "+pages);

		Map<Integer,String>students=new TreeMap<>();
		students.put(100,"Pratik");
		students.put(99,"Kinjal");
		students.put(101,"Dipika");
		System.out.println("TreeMap: "+students);

		Map<Integer,String>data=new Hashtable<>();
		long startTime=System.nanoTime();
		data.put(1,"One");
		data.put(2,"Two");
		long endTime=System.nanoTime();
		long duration=endTime-startTime;
		System.out.println("HashTable: "+data);
		System.out.println("Duration for HashTable is "+duration);

		Map<Integer,String>data1=new ConcurrentHashMap<>();
		long startTime1=System.nanoTime();
		data1.put(1,"One");
		data1.put(2,"Two");
		long endTime1=System.nanoTime();
		long duration1=endTime1-startTime1;
		System.out.println("Concurrent HashMap: "+data1);
		System.out.println("Duration for Concurrent HashMap is "+duration1);
	}
}