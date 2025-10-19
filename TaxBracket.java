package com.codegnan.Assignment4;

import java.util.Scanner;

public class TaxBracket {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double income = sc.nextDouble();
		double salary = ( income < 300000)?(income*0.05):
			            (income >= 300000 && income <= 1000000)?(income*0.10):
			            	(income*0.15);
		double total = (income - salary);
		
		double additional =(income > 2000000)?(income * 0.01):(total);
		double bonus =(income + additional);
		
		System.out.println(total);
		sc.close();
		
		

	}

}
