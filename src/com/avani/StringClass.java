package com.avani;

public class StringClass {
	public static void main(String[] args) {
		String textString = "Hello java World";
		System.out.println(textString.length());
		System.out.println(textString.charAt(5));
		System.out.println(textString.toLowerCase());
		System.out.println(textString.toUpperCase());
		System.out.println(textString.contains("j "));
		System.out.println(textString.startsWith("h"));
		System.out.println(textString.endsWith("d"));
		System.out.println(textString.indexOf("a"));//gives first index
		System.out.println(textString.lastIndexOf("java"));//?
		System.out.println(textString.substring(8));
		System.out.println(textString.substring(4,11));
		String s1 = "Java";
		String s2 = "Java";
		System.out.println("Equals:"+s1.equals(s2));
		System.out.println("Equals ignore case :"+s1.equalsIgnoreCase(s2));
		System.out.println("Replace:"+textString.replace("java", "python"));
		System.out.println(textString.isEmpty());
		System.out.println(textString.isBlank());
		String spaceString = "    JAva ";
		System.out.println("Trim: '"+spaceString.trim()+ "'");
		String fruitString = "Apple,Mango,Banana";
		String[] arr = fruitString.split(",");
		
		System.out.println("Split REsult:");
		for(String value : arr) {
			System.out.println(value);
		}
		
		String joined = String.join("-", "Java","Python","C++");
		System.out.println("Join:"+ joined);
		
		System.out.println("Repeat:" + "Hi ".repeat(4));
	}
}
