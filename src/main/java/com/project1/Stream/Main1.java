package com.project1.Stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main1
{
	public static void main(String[] args)
	{
		List<Order>orders= Arrays.asList(
				new Order("Kinjal",2500,"DELIVERED"),
				new Order("Pratik",1200,"PENDING"),
				new Order("Dipika",5400,"DELIVERED"),
				new Order("Bhavesh",800,"DELIVERED")
		);

		List<String> deliveredCustomers=orders.stream().filter(order->order.getStatus().equals("DELIVERED")).sorted(Comparator.comparing(Order::getAmount)).map(Order::getCustomerName).collect(Collectors.toList());

		System.out.println("Delivered Customres: "+deliveredCustomers);

		Double totalRevenue=orders.stream().filter(order->order.getStatus().equals("DELIVERED")).mapToDouble(Order::getAmount).sum();
		System.out.println("Total Revenue is "+totalRevenue);
	}
}