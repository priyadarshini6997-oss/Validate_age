package com.index;

import java.util.Scanner;

public class Validate_age {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the age: ");
		int age = sc.nextInt();
		if(age>=18 && age<=60) {
			System.out.println("Valid Age");
		}else {
			System.out.println("Invalid age(age need to be between 18 and 60)");
		}
		sc.close();
	}

}
