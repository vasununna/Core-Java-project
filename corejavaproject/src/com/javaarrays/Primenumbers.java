package com.javaarrays;

import java.util.Scanner;


public class Primenumbers {

	static boolean isprime(int n) {
		boolean status = true;
		if(n==0 || n==1) {
			status =  false;
		}
		for(int i=2;i<n;i++) {
		if(n%i==0) {
			status = false;
			break;
		}	
		}
		return status;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array :");
		int size = sc.nextInt();
		
		int[] num = new int[size];
		
		for(int i=0;i<size;i++) {
			num[i] = sc.nextInt();
		}
		for(int i=0;i<num.length;i++) {
			if(!isprime(i)) {
				System.out.print(i + " ");
			}
		}
	}

}
