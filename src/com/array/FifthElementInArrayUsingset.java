package com.array;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FifthElementInArrayUsingset {
public static void main(String[] args) {
	int[] ar = { 14, 34,60, 25, 25,25,25,25,78, 65, 88, 60 };
	 

	// 14,25,34,60,65,78,88
	Set<Integer> set=new HashSet<>();
	for(int i=0;i<ar.length;i++)
	{
		set.add(ar[i]);
	}
	System.out.println(set);
	int largest = Integer.MIN_VALUE;
	int secLar = Integer.MIN_VALUE;
	int thirdLar = Integer.MIN_VALUE;
	int fourtLar = Integer.MIN_VALUE;
	int fifth = Integer.MIN_VALUE;
	
	for (Integer num : set) {
		if (num > largest) {
			fifth = fourtLar;
			fourtLar = thirdLar;
			thirdLar = secLar;
			secLar = largest;
			largest = num;
		} else if (num > secLar) {
			fifth = fourtLar;
			fourtLar = thirdLar;
			thirdLar = secLar;
			secLar = num;
		} else if (num > thirdLar) {
			fifth = fourtLar;
			fourtLar = thirdLar;
			thirdLar = num;

		} else if (num > fourtLar) {
			
			fifth = fourtLar;
			fourtLar = num;

	} 
		else if (num > fifth) {
			fifth = num;

		}

	}
	System.out.println(fifth);
}
}
