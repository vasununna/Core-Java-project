package com.javaarrays;

public class Maxandminelements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] numbers = {11,88,77,22,9,90,44,33,86,69};
		
		int max=numbers[0];
		int min = numbers[0];
		
		for(int i=0;i<numbers.length;i++) {
			if(numbers[i] > max) {
				max=numbers[i];
			}
			else if(numbers[i] < min) {
				min=numbers[i];
			}
		}
//		for(int n:numbers) {
//			if(n>max) {
//				max=n;
//			}
//			else if(n<min) {
//				min=n;
//			}
//		}
		System.out.println("Maximum number is :"+max);
		System.out.println("Minimum number is :"+min);
	}

}
