package com.javasorting;

import java.util.Arrays;

public class Selectionsort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {1, 4, 2, 5, 6, 8};
		int temp=0;
		
		System.out.println("Before sorting :"+Arrays.toString(arr));
		System.out.println();

		for(int i=0;i<arr.length-1;i++) {
			int minindex=i;
		for(int j=i+1;j<arr.length;j++) {
			if(arr[j] < arr[minindex]) {
				minindex=j;
			}
		}		
		System.out.println("minindex(arr)");
		temp=arr[i];
		arr[i]=arr[minindex];
		arr[minindex]=temp;;
		}
		System.out.println("After sorting :"+Arrays.toString(arr));
		
	}

}
