package com.javaarrays;

import java.util.Scanner;
import java.util.Arrays;

public class Scannerarrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array :");
		int size = sc.nextInt();
		
		int[] numbers = new int[size];
		
		System.out.println("Enter the elements in the array :");
		for(int i=0;i<size;i++) {
			numbers[i]=sc.nextInt();
		}
		System.out.println(Arrays.toString(numbers));
	}

}
