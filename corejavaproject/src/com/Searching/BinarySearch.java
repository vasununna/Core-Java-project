package com.Searching;

import java.util.Scanner;

public class BinarySearch {

	static int Binarysearch(int arr[],int key) {
		int low=0;
		int high=arr.length-1;
		
		while(low<=high) {
			int mid = low+(high-low)/2;
			if(arr[mid]==key) {
				return mid;
			}
			else if(key < arr[mid]) {
				high = mid-1;
			}
			else {
				low = mid + 1;
			}
		}
		return -1;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int[] arr = {10,20,30,40,50,60};
		
		System.out.println("Binary Search :");
		System.out.println();
		
		System.out.println("Enter the element to search :");
		int key = sc.nextInt();
		
		int index=Binarysearch(arr,key);
		
		System.out.println("Element found at index :"+index);
	}

}
