package com.Collections;

import java.util.ArrayList;
import java.util.List;

public class FindMissingNumbers {

	public static void main(String[] args) {
		
		List<Integer> I = new ArrayList<>();

		I.add(1);
		I.add(3);
		I.add(5);
		I.add(7);

		System.out.println(I);

		int min = I.get(0);
		int max = I.get(I.size() - 1);

		for (int i = min; i <= max; i++) {
			if (!I.contains(i)) {
				System.out.println("Missing Numbers are :" + i + " ");
			}

		}

	}

}
