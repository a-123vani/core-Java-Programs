package com.avani;

public class StringImmutable {
	public static void main(String[] args) {
		String nameString = "Java";
		nameString= nameString.concat("Prog");//wrong way
		System.out.println(nameString);
	}
}
