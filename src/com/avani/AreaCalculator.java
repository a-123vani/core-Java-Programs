package com.avani;
class Area{
	void area(int side) {
		System.out.println("Area of square is with side "+side+" is "+side*side);
	}
	void area(int length,int breadth) {
		System.out.println("Area of rectangle is "+length*breadth);
	}
}


public class AreaCalculator {
	public static void main(String[] args) {
		Area a = new Area();
		a.area(8);
		a.area(67, 07);
	}
}
