package com.codegnan.Assignment4;

import java.util.Scanner;

public class DayGreeting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter hours ");
		int hours = sc.nextInt();
		String time = (hours >=5 && hours <=  12)?("Good Morning"):
			        (hours >= 12 && hours <=15)?("Good Afternoon"):
			        (hours >= 5 && hours <= 20)?("Good Evening"):("Good Night");
		System.out.println(time);
		sc.close();
		
			        	

	}

}
