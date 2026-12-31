package com.Collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class CountEvenOdd {

	public static void main(String[] args) {

		Collection<Integer> C = new ArrayList<>();

		C.add(1);
		C.add(2);
		C.add(3);
		C.add(4);
		C.add(5);
		C.add(6);
		C.add(7);
		C.add(8);
		C.add(9);

		System.out.println(C);

		Iterator<Integer> ite = C.iterator();

		int evencount = 0;
		int oddcount = 0;
		while (ite.hasNext()) {

			int n = ite.next();

			// System.out.println(ite.next());
			if (n % 2 == 0) {
				evencount++;
			} else {
				oddcount++;

			}

		}

		System.out.println("Even numbers count " + evencount);

		System.out.println("Odd numbers count " + oddcount);

	}

}
