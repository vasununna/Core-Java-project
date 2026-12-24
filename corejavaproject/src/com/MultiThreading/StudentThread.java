package com.MultiThreading;

public class StudentThread extends Thread {
	
	int studentID;
	String studentName;
	int attendance;
	
	public StudentThread(int studentID, String studentName, int attendance) {
		
		this.studentID = studentID;
		this.studentName = studentName;
		this.attendance = attendance;
	}
	
	public static void main(String[] args) {
		
		StudentThread S = new StudentThread(1,"Vignan",78);
		StudentThread S1 = new StudentThread(2, "Karthik", 74);
		StudentThread S2 = new StudentThread(3,"Pavan", 80);
		
		S.start();
		S1.start();
		S2.start();
		
	}
	
	

	@Override
	public void run() {
		
		System.out.println("Students Details ");
		System.out.println(studentID);
		System.out.println(studentName);
		System.out.println(attendance);
		
	}
	

}
