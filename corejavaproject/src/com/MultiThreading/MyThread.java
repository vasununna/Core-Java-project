package com.MultiThreading;

public class MyThread extends Thread {

	public static void main(String[] args) {
		
		MyThread M = new MyThread();
		
		M.start();
		for(int i=0;i<=5;i++) {
		System.out.println("Start");
		}
		
	}
	@Override
	public void run() {
		for(int i=0;i<=5;i++) {
		System.out.println("Run");
		}
	}
}
