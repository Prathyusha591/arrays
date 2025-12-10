package com.codegnan.arrays;

public class MissingNumberFinder {
	
	public static int findMissingNumber(int[] arr) {
	    int n=arr.length+1;
	    
	    int expectedSum=n*(n+1)/2;
	    int actualsum = 0;
	    
	    for (int num:arr) {
	    	actualsum += num;
	    }
	    return expectedSum - actualsum;
	}
	
	public static void main(String[] args) {
		int[] arr1= {1,2,4,5};
		System.out.println("missing number:"+findMissingNumber(arr1));
		int[] arr2= {1,3,2,6,7,5,4,10,9};
		System.out.println("missing number:"+findMissingNumber(arr2));
	}
	
}
	
	    


		

	


