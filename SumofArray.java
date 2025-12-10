package com.codegnan.arrays;

import java.util.Scanner;

public class SumofArray {

	public static void main(String[] args) {
		int[] number = {10,20,30,40,50};
		
		int sum=0;
		
//      for(int i=0;i<number.length;i++) {
//          sum+=numbers[i];
//      }
		for(int x:number) {
			sum+=x;
		}
		System.out.println("Sum of elements in an array : "+sum);
		
		}

	}


