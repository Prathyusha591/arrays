package com.codegnan.arrays;

import java.util.Scanner;

public class Arrays {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the array size");
		int size=scanner.nextInt();
		
		int[] numbers=new int[size];
		
		for (int i = 0; i < size; i++) {
			System.out.println("Element at index : "+i+" : ");
			numbers[i] = scanner.nextInt();
		}
		
		System.out.println("Elements in array : ");
		for(int x:numbers) {
			System.out.println(x);
		}
	}

}
			
			
		
		
		
			
			
			
			
		
		

	

}
