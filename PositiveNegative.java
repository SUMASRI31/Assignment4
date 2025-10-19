package com.codegnan.Assignment4;

import java.util.Scanner;

public class PositiveNegative {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		String a=(num > 0)?("Positive"):
			   (num < 0)?("Negative"):("Zero");
		System.out.println(a);
		sc.close();
				

	}

}
