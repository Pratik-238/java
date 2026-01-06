// Write a Java program that takes two integers as input from the user and performs division, handling division by zero and invalid input types. 

import java.util.Scanner;

public class practical01 {
	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);

		System.out.println("Enter first integer value :-");
		int num1 = s.nextInt();

		System.out.println("Enter second integer value :-");
		int num2 = s.nextInt();

		System.out.println("Enter operation to perform :-");
		System.out.println("1 - Addition");
		System.out.println("2 - Subtraction");
		System.out.println("3 - Multiplication");
		System.out.println("4 - Division");
		System.out.println("5 - Modulus");

		int value = s.nextInt();

		try {
			switch (value) {
				case 1:
					System.out.println("Addition becomes : " + (num1 + num2));
					break;

				case 2:
					System.out.println("Subtraction becomes : " + (num1 - num2));
					break;

				case 3:
					System.out.println("Multiplication becomes : " + (num1 * num2));
					break;

				case 4:
					System.out.println("Division becomes : " + (num1 / num2));
					break;

				case 5:
					System.out.println("Modulus value becomes : " + (num1 % num2));
					break;

				default:
					System.out.println("Invalid operation selected");
			}
		} catch (ArithmeticException e) {
			System.out.println("Divide by zero is not allowed");
			System.out.println("Exception is : " + e);
		}

		s.close();
	}
}
