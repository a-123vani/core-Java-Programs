package com.avani;

import java.util.LinkedHashMap;

public class TreeHashMapDemo {
	public static void main(String[] args) {
		LinkedHashMap<Integer, String> lhs= new LinkedHashMap<Integer, String>();
		lhs.put(1, null);
		lhs.put(2, "vani");
		lhs.put(4,"ak");
		lhs.put(3, "vani");
		System.out.println(lhs);

	}
}
