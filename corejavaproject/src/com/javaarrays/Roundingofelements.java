package com.javaarrays;

public class Roundingofelements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {99,95,71,84,81,75,60};
		
		for(int i=0;i<arr.length;i++) {
			
			int remainder = arr[i]%10;
			
			if(remainder >= 5) {
				arr[i]=arr[i]+(10-remainder);
			}
			else {
				arr[i]=arr[i]-remainder;
			}
			System.out.println(arr[i]);
		}
	}

}
