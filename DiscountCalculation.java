package com.codegnan.Assignment4;

import java.util.Scanner;

public class DiscountCalculation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double num = sc.nextDouble();
		double discount = (num >= 1000)?(num*0.20):
			              (num > 500 && num <= 999)?(num*0.10):(num);
		double total = num - discount;
		System.out.println(total);
		sc.close();
		
			            	  

	}

}
