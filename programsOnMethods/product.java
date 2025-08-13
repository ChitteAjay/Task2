package com.programsOnMethods;

public class product {
	public static void productDetails() {
		String name="Suzuki";
		int price = 50000;
		String category="Car";
		System.out.println("Name of the product is :"+name);
		System.out.println("Price of the product is :"+price);
		System.out.println("Category of the product is :"+category);

	}
	public static double afterDiscount(double a,double b) {
		//double price=50000;
		double discount =(a*10)/100;
		return a-discount;
		
		
	}
	public static int stockCheck(int quantity) {
		
		int count=0;
		for(int i=0;i<quantity;i++) {
		if(quantity>=1) {
			
			count++;
			
		}
	
	}
		return count;
	}
	public static void outOfStock(int stock) {
		if(stock<5)
			System.out.println("product is going out of stock.Hurry Up!");
		
	}

	public static void main(String[] args) {
		productDetails();
		System.out.println("After discount the amount is"+afterDiscount(50000,10.0));
		System.out.println("Available products :"+stockCheck(0));
		outOfStock(4);
		
	}

}
