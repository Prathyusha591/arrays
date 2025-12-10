package com.codegnan.arrays;

public class CountOccurnces {

	public static void main(String[] args) {
		int[] numbers = {1,2,3,2,3,4,2,1,2,2};
		int count = 0;
		int target = 2;
		for (int num : numbers) {
			if (num == target) {
				count++;
			}
		}
		System.out.println("occuremces of " + target + " in an array " + count);
			}
		
}

	


