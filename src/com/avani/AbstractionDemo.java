package com.avani;

//abstract class ATM {
//	abstract void withdraw ();//contret method
//}
//class HDFC extends ATM{
//	void withdraw() {
//		System.out.println("money  withdrawed");
//	}
//}
abstract class Payment{
	abstract void pay();
}
class upiPayment extends Payment{
	void pay() {
		System.out.println("Payment succesful");
	}
}

public class AbstractionDemo {
	public static void main(String[] args) {
//		ATM a = new HDFC() ;
//		a.withdraw();
		Payment payment = new upiPayment();
		payment.pay();
	}
}
