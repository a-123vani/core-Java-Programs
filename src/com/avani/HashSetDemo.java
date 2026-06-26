package com.avani;
//does not allow duplicates
//insertion order is not reserved 
import java.util.HashSet;

public class HashSetDemo {
	public static void main(String[] args) {
		HashSet<String> hSet=new HashSet<String>();
		hSet.add("avani");
		hSet.add("avani");
		hSet.add("avani");
		hSet.add("av");
		hSet.add("ava");
		System.out.println(hSet);
	}
}
