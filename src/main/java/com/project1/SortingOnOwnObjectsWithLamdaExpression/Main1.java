package com.project1.SortingOnOwnObjectsWithLamdaExpression;

import java.util.ArrayList;
import java.util.List;

public class Main1
{
	public static void main(String[] args)
	{
		List<Student> students=new ArrayList<>();
		students.add(new Student("Pratik",10));
		students.add(new Student("Dipika",5));
		students.add(new Student("Bhavesh",12));
		students.sort((s1,s2)->s1.marks-s2.marks);

		System.out.println("Sorted Students by Marks: "+students);
	}
}