package com.avani;

interface atm {
	//interface cannot contain normal method i.e, non-concrete methods
	void withdraw();
}
class axis implements atm{
	public void withdraw() {
		System.out.println("Money withdrawed");
	}
}


public class InterfaceDemo {
	public static void main(String[] args) {
		axis axis = new axis();
		axis.withdraw();
	}
}
