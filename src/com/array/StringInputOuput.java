package com.array;

import java.util.ArrayList;
import java.util.List;

public class StringInputOuput {

	public static void main(String[] args) {
		String input = "Jay, neetu,sachin";

		String inputstr[] = input.split(",");
		List<String> list = new ArrayList<>();
		for (String s : inputstr) {
			String str = s.toUpperCase().trim();
			list.add("\"" + str + "\"");
		}
		System.out.println(list);
	}

}
