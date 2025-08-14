package com.ifelse;

import java.util.Scanner;

public class TriangleValidity_4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("input 3 angles");
		
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		
		if(a + b + c == 180) {
			System.out.println("valid traingle");
		} else {
			System.out.println("invalid triangle");
		}
	}

}
