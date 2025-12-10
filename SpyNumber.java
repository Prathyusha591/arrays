package com.codegnan.arrays;

import java.util.Scanner;

public class SpyNumber {
	public static boolean isSpyNumber(int number) {
		int sum=0;
		int product=1;
		int digit;
		while(number!=0) {
			digit=number%10;
			sum+=digit;
			number/=10;
		}
		return sum==product;
	}
	
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=scanner.nextInt();
		if(isSpyNumber(n)) {
			System.out.println(n+"is a spy number.");
			
		}else {
			System.out.println(n+"is not a spy number.");
		}
		scanner.close();
		
	}
}
	


