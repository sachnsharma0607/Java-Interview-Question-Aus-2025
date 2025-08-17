package com.array;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StringInputOuputJava8 {
public static void main(String[] args) {
	String str = "Jay, neetu,sachin";
	
	System.out.println(Stream.of(str.split(",")).map(s-> "\"" +s.toUpperCase().trim()+"\"").collect(Collectors.toList()));
	
}
}
