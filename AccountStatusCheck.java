package com.codegnan.Assignment4;

import java.util.Scanner;

public class AccountStatusCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int bank = sc.nextInt();
		String account = (bank >= 1000)?("Good Standing"):
			              (bank >500 && bank <= 999)?("Low Balance"):("account overdrawn");
		
	System.out.println(account);
	sc.close();
		

	}

}
