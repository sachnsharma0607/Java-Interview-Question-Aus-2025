package com.array;

import java.util.ArrayList;

public class ReverserString {
	public static void main(String[] args) {
		String input = "my name is neetu";
		String out = "ut eens ie manym";
		String rev = "";
		ArrayList<Integer> sapcelist = new ArrayList<>();
		for (int i = 0; i < input.length(); i++) {
			char c = input.charAt(i);
			if (c == ' ') {
				sapcelist.add(i);
			}
		}
		int index = sapcelist.size();
		int count = 0;
		int count2 = 0;
		boolean flag = true;
		System.out.println(sapcelist);
		String removespace = input.replaceAll(" ", "");
		for (int i = removespace.length() - 1; i >= 0;) {
			while (flag) {
				int val = sapcelist.get(count);
				if (val == count2) {

					rev = rev + " ";
					count++;
					count2++;
					if (index == count) {
						flag = false;
					}
				} else {
					rev = rev + removespace.charAt(i);
					i--;
					count2++;
				}
			}
			rev = rev + removespace.charAt(i);
			i--;
			count2++;

		}
		System.out.print(rev);

	}
}
