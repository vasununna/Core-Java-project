package com.javaarrays;

import java.util.Scanner;

public class Namesstartswith {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		String[] names = new String[5];
		
		System.out.println("Enter the names :");
		
		for(int i=0;i<names.length;i++) {
		 names[i] = sc.next();
		}
		
		for(int i=0;i<names.length;i++) {
			if(names[i].startsWith("v") && names[i].endsWith("n")) {
				System.out.println(names[i]);
			}
		}
	}

}
