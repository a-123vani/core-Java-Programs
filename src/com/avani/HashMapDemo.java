package com.avani;

import java.util.HashMap;
//sort keys in mumerical and alphabetical order
//insertion order not preserved
public class HashMapDemo {
	public static void main(String[] args) {
//		HashMap<Integer, String> hs= new HashMap<Integer, String>();
//		hs.put(1, null);
//		hs.put(2, "vani");
//		hs.put(4,"ak");
//		hs.put(3, "vani");
//		System.out.println(hs);
		HashMap<String, String> hs= new HashMap<String, String>();
		hs.put("a", null);
		hs.put("c", "vani");
		hs.put("d","ak");
		hs.put("b", "vani");
		System.out.println(hs);

	}
}
