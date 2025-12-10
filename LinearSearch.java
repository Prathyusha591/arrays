package com.codegnan.arrays;

public class LinearSearch {
	public static int linearSearch(int[] array,int x) {
		int n=array.length;
		for(int i=0;i<n;i++) {
			if(array[i]==x) {
				return i;
			}
		}
		return-1;
	}
	
	public static void main(String[] args) {
		int[]array= {2,4,0,1,9};
		int x=9;
		int result=linearSearch(array,x);
		if(result==-1) {
			System.out.println("element not found");
		}else {
			System.out.println("Element found at index:"+result);
		}

	}

}
