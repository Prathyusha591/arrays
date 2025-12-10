package com.codegnan.arrays;

import java.util.Scanner;

public class Multidimensional {

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		int[][][] a= {{{10,20,30},{40,50}},{{60},{70,80},{90,100,110}}};
		System.out.println(a[0][1][1]);
		System.out.println(a[1][0][2]);
		System.out.println(a[1][2][1]);
		System.out.println(a[1][2][2]);
		System.out.println(a[2][1][0]);
		System.out.println(a[1][1][1]);
		
	}
	
}

	


