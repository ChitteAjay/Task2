package com.programsOnMethods;

public class Car {
	public static void carDetails() {
	
	String brand="Mahindra";
	String model="XUV 700";
	String price="21.8 Lakhs";
	System.out.println("Brand :"+brand);
	System.out.println("Model :"+model);
	System.out.println("Price :"+price);
	}
	public static double mileage(double fuel,double distance) {
		double mileage=distance/fuel;
		return mileage;
	}
	public static void maintainance() {
		int km=4000;
		if(km>5000)
			System.out.println("give the vehicle to maintainance");
		else
			System.out.println("no need of maintainanace");
		
	}
	public static double resaleValue(double price ,double depreciation) {
		return price-depreciation;
	}
	
	public static void main(String[] args) {
		carDetails();
		System.out.println("Mileage :"+mileage(1.6,60));
		maintainance();
		System.out.println("Resale Value :"+resaleValue(60000,2000));
		

		
	}

}
