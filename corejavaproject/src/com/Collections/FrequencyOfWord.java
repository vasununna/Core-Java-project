package com.Collections;

import java.util.HashMap;

public class FrequencyOfWord {

	public static void main(String[] args) {
		
		String Str = "Java is Simple Java is Powerfull";
		
		Str=Str.toLowerCase();
		
		String [] arr = Str.split("\\s+");
		
		HashMap<String,Integer> H = new HashMap<>();
		
		for(int i=0;i<arr.length;i++) {
			if(!H.containsKey(arr[i])){
				H.put(arr[i], 1);
			}
			else {
				H.put(arr[i], H.get(arr[i])+1);
			}
			//System.out.println(H);
		}
		System.out.println(H);
		System.out.println();
		
		for(int j=0;j<arr.length;j++) {
			if(H.get(arr[j])>1) {
			System.out.println(arr[j]);
			}
			//System.out.println(arr[j]);

		}
	}

}
