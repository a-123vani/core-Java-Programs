package com.avani;

public class ExceptionHandling {
	
	public static void main(String[] args) {
		int x =0;
		int y =9;
		try {
			int result = y/x;
			System.out.println(result);
		} catch (Exception e) {
			System.out.println("cannot devide by zero");
		}
	}
}
