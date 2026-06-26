package com.avani;

class BoilWater extends Thread{
	public void run() {
		System.out.println("Boiling water ");
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Water is boiling");
	}
	
}
class BoilMilk extends Thread{
	public void run() {
		System.out.println("boiling Milk");
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Milk is ready");
	}
}

class GrindCoffee extends Thread{
	public void run() {
		System.out.println("Grinding coffee beans");
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Coffee powder is ready");
	}
}

public class CoffeeMachine {
	public static void main(String[] args) {
		BoilWater boilWater = new BoilWater();
		BoilMilk boilMilk = new BoilMilk();
		GrindCoffee grindCoffee = new GrindCoffee();
		boilWater.start();
		try {
			boilWater.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		boilMilk.start();
		try {
			boilMilk.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		grindCoffee.start();
		try {
			grindCoffee.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Your coffee is ready!");
	}
}
