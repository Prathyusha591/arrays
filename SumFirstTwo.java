package com.codegnan.arrays;

public class SumFirstTwo {
	
	public static int sumFirstTwo(int[] arr) {
		if(arr==null||arr.length==0) {
			return 0;
			
		}else {
			if(arr.length==1) {
				return arr[0];
			}else {
				return arr[0]+arr[1];
			}		
		}
	}
    public static void main(String[] args) {
   		int[] arr1= {1,2,3};
   		System.out.println("sum"+sumFirstTwo(arr1));
   		int[] arr2= {5,5};
   		System.out.println("sum"+sumFirstTwo(arr2));
   		int[] arr3= {8};
   		System.out.println("sum"+sumFirstTwo(arr3));
   		int[] arr4= {};
   		System.out.println("sum"+sumFirstTwo(arr4));
   		int[] arr5= {8,2,7,0};
   		System.out.println("sum"+sumFirstTwo(arr5));

	}

}
