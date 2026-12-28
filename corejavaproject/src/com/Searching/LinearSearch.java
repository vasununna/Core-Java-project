package com.Searching;

import java.util.Scanner;

public class LinearSearch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Linear Search");
		System.out.println();
		System.out.println("Enter the element to search :");
		int key = sc.nextInt();
		
		int[] arr = {10,20,30,40,50,60};
		boolean status=false;
		for(int i=0;i<arr.length;i++) {
				if(arr[i]==key) {
					System.out.println("Element found at index :"+i);
					status = true;
					break;
				}
		}
		if(!status) {
		System.out.println("Element found ");
		}
	}

}
