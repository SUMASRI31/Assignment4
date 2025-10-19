package com.codegnan.Assignment4;

import java.util.Scanner;

public class TempearatureCalculation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int temp = sc.nextInt();
		String weather=(temp > 30)?("Hot"):
			           (temp >= 15 && temp <= 30)?("Moderate"):("Cold");
		System.out.println(weather);
		sc.close();
			        	   
			       

	}

}
