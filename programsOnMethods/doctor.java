package com.programsOnMethods;
import java.util.*;

public class doctor {
	public static void doctorDetails() {
		String doctor_name="Suresh";
		String specialization="Cardiologist";
		System.out.println("doctors name is :"+doctor_name);
		System.out.println("Specialization is:"+specialization);
	}
	public static double BMI(double height,double weight) {
		double bmi=weight/(height*height);
		return bmi;
		
	}
	public static void healthStatus(double BMI) {
			
		 if(BMI<=18.5)
			System.out.println("Underweight");
		 else if(BMI>18.5 && BMI<=24.9)
			System.out.println("Healthy");
		else if(BMI>25 && BMI<=29.9)
			System.out.println("Overweight");
		
		else 
			System.out.println("Obesity");
			
	}
	public static void Admission(double BMI) {
		if(BMI<=18.5 || BMI>=29.9)
			System.out.println("Patient should take admission");
		else 
			System.out.println("no need of admission");
	}

	public static void main(String[] args) {
		doctorDetails();
		System.out.println("BMI of the person is:"+BMI(1.829,80));
		healthStatus(24.9);
		Admission(16.6);
	}

}
