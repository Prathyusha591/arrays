package com.codegnan.arrays;

public class BinarySearch {
	public static int binarySearch(int array[],int x,int low,int high) {
		while(low<=high) {
			int mid=low+(high-low)/2;
			if(x==array[mid]) {
				return mid;
			}
			if(x>array[mid]) {
				low=mid+1;
			}else {
				high=mid-1;
			}
			}
		return-1;
		}
	
	public static void main(String[] args) {
        int[] array= {3,7,6,8,9};
        int n=array.length;
        int x=8;
        int result=binarySearch(array,x,0,n-1);
        if(result==-1) {
        	System.out.println("element not found");
        }else {
        	System.out.println("Element found at index "+result);
        };
	
	}
}
