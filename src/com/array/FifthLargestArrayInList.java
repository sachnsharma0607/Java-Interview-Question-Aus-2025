package com.array;

import java.util.*;

public class FifthLargestArrayInList {

	public static void sortArray(int[] ar) {
		for (int i = 0; i < ar.length - 1; i++) {
			for (int j = 0; j < ar.length - 1; j++) {
				if (ar[j] > ar[j + 1]) {
					int temp = ar[j];
					ar[j] = ar[j + 1];
					ar[j + 1] = temp;
				}
			}
		}
		System.out.print("" + Arrays.toString(ar));
	}

	public static int removeDuplicate(int[] ar) {
		int rd = 0;
		for (int i = 1; i < ar.length; i++) {
			if (ar[rd] != ar[i]) {
				rd++;
				ar[rd] = ar[i];
			}
		}
		return rd + 1;
	}

	public static void rss(int[] ar) {
		int largest = Integer.MIN_VALUE;
		int secLar = Integer.MIN_VALUE;
		int thirdLar = Integer.MIN_VALUE;
		int fourtLar = Integer.MIN_VALUE;
		int fifth = Integer.MIN_VALUE;

		for (int num : ar) {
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

			} else if (num > fifth) {
				fifth = num;

			}

		}
		System.out.println(fifth);
	}

	public static void main(String[] args) {
		int[] ar = { 14, 60, 34, 25, 78, 65, 88, 60 };
		sortArray(ar);
		int rd = removeDuplicate(ar);
		for (int i = 0; i < rd; i++) {
			System.out.println(ar[i]);

		}

		rss(ar);
	}
}
