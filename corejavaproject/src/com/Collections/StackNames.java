package com.Collections;


import java.util.Stack;

public class StackNames {

	public static void main(String[] args) {

		Stack<String> N = new Stack<>();

		N.push("Rohit");
		N.push("Virat");
		N.push("Rahul");
		N.push("Jadeja");
		N.push("Bumrah");
		
		System.out.println(N);
		
		N.push("Rahul");
		N.pop();
		N.search("Jadeja");
		System.out.println(N);
		
	}

}
