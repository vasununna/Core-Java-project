package com.javasorting;

import java.util.Arrays;

public class Bubblesort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {4,3,2,1};
		
		int temp=0;
		int count1=0;
		int count2=0;
		
		System.out.println("Bubble Sort");
		System.out.println();
		System.out.println("Before sorting :");
		System.out.println(Arrays.toString(arr));
		System.out.println();
		
		for(int i=0;i<arr.length-1;i++) {
			count1++;
			
			boolean flag=false;
			
			for(int j=0;j<arr.length-i-1;j++) {
				count2++;
				if(arr[j] > arr[j+1]) {
				temp = arr[j];
				arr[j] = arr[j+1];
				arr[j+1] = temp;
				
				flag=true;
				
				if(!flag) {
					break;
				}
					}
				}
			
			}
		System.out.println(count1);
		System.out.println(count2);
		
		System.out.println("After sorting :");
		System.out.println(Arrays.toString(arr));

	}

}
