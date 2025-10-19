package com.codegnan.Assignment4;

import java.util.Scanner;

public class Age {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int age =  sc.nextInt();
		String old = (age<=12)?("Child"):(age>=12  && age<=19)?("Teenager"):(age >= 20 && age <= 64)?("Adult"):(age >= 65)?("Senior"):("older");
		System.out.println(old);
		sc.close();
		
		
		
				

	}

}
