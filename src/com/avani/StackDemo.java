package com.avani;

import java.util.Stack;

public class StackDemo {
	public static void main(String[] args) {
		Stack<String> books=new Stack<String>();
		books.push("ncert");
		books.push("fictional");
		books.push("autobiography");
		System.out.println("All books:"+books);
		System.out.println("removed 1 book:"+books.pop());
		System.out.println("total books:"+books);
		System.out.println("removed 1 book:"+books.pop());
		System.out.println("total books:"+books);
		
	}
}
