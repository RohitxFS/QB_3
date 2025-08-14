package com.ifelse;

import java.util.Scanner;

public class LeapYearChecker_5 {
  public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	 System.out.println("Enter a year");
	 
	 int year = sc.nextInt();
	 
	 if(year % 4 ==0) {
		 if(year % 100 !=0 ) {
			 System.out.println("it is leap year");
		 } else {
			if(year % 400 == 0) {
				System.out.println("it is a leap year");
			} else {
				System.out.println("not a leap year");
			}
		 }
	 } else {
		 System.out.println("not a leap year");
	 }
	 
}
}
