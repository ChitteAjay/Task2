package com.programsOnMethods;
import java.util.*;
public class student {
	
	public static void studentDetails() {
		
		String name="AJAY";
		int rollno=57;
		String branch="CSE";
		System.out.println("Student name is :"+name);
		System.out.println("Student Roll Number is :"+rollno);
		System.out.println("Student branch is :"+branch);
	}
	public static int studentMarks(int a,int b,int c) {
		
		int total_marks=a+b+c;
		System.out.println("Total Marks of Student is :"+total_marks);
		return total_marks;
		
		
	}
	public static String grade(double per) {
		if(per>90)
			return "A+";
		else if(per>80)
			return "A";
		else if(per>70)
			return "B";
		else if(per>50)
			return "C";
		else 
			return	"FAIL";	
		
	}
	public static String  eligibilityCheck(double percentage) {
		if(percentage>80)
			return "Eligible";
		else 
			return "not Eligible";
		
	}
	
	public static void main(String[] args) {
		studentDetails();
		studentMarks(80,90,95);
		System.out.println("Sudent grade is :"+grade(76.6));
		System.out.println("Scholarship :"+eligibilityCheck(93.5));

	}
	
	}


