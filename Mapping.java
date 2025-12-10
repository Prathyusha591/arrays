package com.codegnan.arrays;
import java.util.HashMap;

public class Mapping {

	public static void main(String[] args) {
			int[] mapping=new int[5];
			mapping[1]=2;
			mapping[2]=5;
			mapping[3]=2;
			mapping[4]=1;
			String[] symbols= {"--->","-->","->",">"};
			for(int i=1;i<=4;i++) {
				System.out.println(i+symbols[i-1]+mapping[i]);
			}
			
		}

	}
		
	


