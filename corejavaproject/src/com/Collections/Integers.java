package com.Collections;

import java.util.ArrayList;
import java.util.Collection;

public class Integers {

	public static void main(String[] args) {
		
		Collection<Integer> I = new ArrayList<>();
		
		I.add(90);
		I.add(50);
		I.add(20);
		I.add(40);
		I.add(100);
		I.add(10);
		I.add(60);
		
		System.out.println(I);
		
		I.addAll(I);
		
		System.out.println(I);
		
		//I.remove(10);
		
	}

}
