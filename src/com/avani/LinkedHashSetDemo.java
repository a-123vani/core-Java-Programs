package com.avani;

//insertion order is preserved 
//no duplicates
import java.util.LinkedHashSet;

public class LinkedHashSetDemo {
	public static void main(String[] args) {
		LinkedHashSet<String> linkedHashSet=new LinkedHashSet<String>();
		linkedHashSet.add("avani");
		linkedHashSet.add("avani");
		linkedHashSet.add("avani");
		linkedHashSet.add("av");
		linkedHashSet.add("ava");
		System.out.println(linkedHashSet);
	}
}
