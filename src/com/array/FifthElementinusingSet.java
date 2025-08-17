package com.array;

import java.awt.font.NumericShaper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class FifthElementinusingSet {
	public static void main(String[] args) {

//		Integer[] numbers = { 14, 34, 60, 25, 25, 25, 25, 25, 78, 65, 88, 60, 10, 11, 12, 14, 13, 15, 18, 17, 19, 18,
//				20, 22, 25, 23, 21, 24, 26, 282, 27, 29, 30, 39, 37, 35, 33, 31, 32, 36, 343, 38, 40, 48, 42, 46, 47,
//				41, 46, 43, 48, 42, 45, 44, 43, 55 };
		
		
		Integer[] numbers = { 14, 34,60, 25, 25,25,25,25,78,26 , 38 , 56 , 45, 101, 65, 88, 60 };
		
		List<Integer> sortlist=new ArrayList<>(new TreeSet(Arrays.asList(numbers)));
		System.out.println(sortlist);
		//Collections.reverse(sortlist);
		int n=sortlist.size();
		
		
		System.out.println(sortlist.get(n-10));
		
	}
}
