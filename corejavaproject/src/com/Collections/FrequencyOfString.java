package com.Collections;


import java.util.HashMap;
import java.util.Map;

public class FrequencyOfString {

	public static void main(String[] args) {
		
		String str = "Hello";
		
		HashMap<Character,Integer> H = new HashMap<>();
		
		for(int i=0;i<str.length();i++) {
			
			char ch=str.charAt(i);
			
			if(H.containsKey(ch)) {
				H.put(ch,H.get(ch)+1);
			}
			else {
				H.put(ch, 1);
			}
			
		}
		for(Map.Entry<Character,Integer> entry:H.entrySet()) {
			System.out.println(entry.getKey() + "-" +entry.getValue());
		}
				
	}

}
