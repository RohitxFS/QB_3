package com.ifelse;

import java.util.Scanner;

public class CharacterClassifier_2 {
  public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("enter any single character");
	char ch = sc.next().charAt(0);
	  
	  if(ch >= 'A' && ch <= 'Z') {
		  System.out.println("it is a uppercase");
	  } else if (ch >= 'a' && ch<= 'z') {
		  System.out.println("it is an lowercase");
	  } else if (ch >= '1' && ch <= '9') {
		  System.out.println("it is an digit");
	  } else {
		  System.out.println("it is an special character");
	  }
  }
}
