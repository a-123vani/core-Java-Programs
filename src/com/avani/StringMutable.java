package com.avani;

public class StringMutable {
	public static void main(String[] args) {
		//NOT THREAD SAFE  
		StringBuilder sBuilder = new StringBuilder("java");
		sBuilder.append("programming ");
		System.out.println(sBuilder);
		
		//THREAD SAFE
		StringBuffer  sBuffer= new StringBuffer("java");
		sBuffer.append("program");
		System.out.println(sBuffer);
	}
}
