package com.avani;
//method overriding
//class Women{
//	void work() {//public by default
//		System.out.println("WOmen");
//	}
//}
//class teacher extends Women{
//	void work() {
//		System.out.println("teaching");
//	}
//}
class Employee{
	void work() {
		System.out.println("Employee works");
	}
}
class Developer extends Employee{
	void work() {
		System.out.println("Developer works");
	}
}

public class PolymorphismDemo2 {
	public static void main(String[] args) {
//		Women w = new Women();
//		w.work();
		Developer dev = new Developer();
		dev.work();
	}
}
