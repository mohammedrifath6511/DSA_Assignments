package Assignments;

import java.util.Scanner;

import org.w3c.dom.ls.LSOutput;

public class Assignmentone {
	public static void main(String[] args) {
		
		Scanner inScanner = new Scanner(System.in);
//		System.out.println("Enter a positive number ");
//		int oddOreven = inScanner.nextInt();
//		System.out.println("Enter ur full name");
//		String nameString = inScanner.nextLine();
//		if(oddOreven <= 0) {
//			System.out.println("Invalid number ");
//		}
//		else if (oddOreven % 2 == 0) {
//			System.out.println("Even number ");
//		}
//		else {
//			System.out.println("Odd number");
//		}
		
//		System.out.println("hello " + nameString + " " + "Welcome to our house worming :");
//		System.out.println("enter the principal");
//		int principal = inScanner.nextInt();
//		System.out.println("enter the time");
//		int time = inScanner.nextInt();
//		System.out.println("enter the rate");
//		int rate = inScanner.nextInt();
//		int simpleInterest = (principal * rate * time) / 100;
//		System.out.print("So the Simple Interest is : ");
//		System.out.println(simpleInterest);
		
//		int num1 = inScanner.nextInt();
//		int num2 = inScanner.nextInt();
//		String opString = inScanner.next();
//		
//		if(opString == " + ") {
//			System.out.println(num1 + num2 );
//		}
//		else if (opString == "-") {
//			System.out.println(num1 - num2);
//		}
//		else if (opString == "*") {
//			System.out.println(num1 * num2);
//		}
//		else {
//			System.out.println(num1 / num2);
//		}
//		System.out.println("hi");
//		System.out.print("rate of INR to USD is : 0.012");
//		float rate = inScanner.nextFloat();
//		Long b = inScanner.nextLong();
//		if(a > b) {
//			System.out.println(a);
//		}
//		else {
//			System.out.println(b);
//		}
//		System.out.print("Enter a money in INR : ");
//		int a = inScanner.nextInt();
//		double value = a * rate;
//		System.out.println(value + " " + "USD");
					
//		int fiboNumber = inScanner.nextInt();
//		int first = 0;
//		int second = 1;
//		int count = 0;
//		if(fiboNumber == 0) {
//			System.out.print("Answer is : ");
//		}
//		if(fiboNumber == 1) {
//			System.out.print("Answer is : ");
//		}
//		
//		for(int i = 2; i <= fiboNumber; i++) {
//			count = first + second; // 3
//			first = second; // 2
//			second = count; // 3
//		}
//		System.out.println(count);
//		System.out.print("Enter a string for palindrome : ");
//		String palindromeString = inScanner.next();
//		// Convert to lower case for case sensitive 
//		palindromeString = palindromeString.toLowerCase();
//		
//		String revString = "";
//		for(int i = palindromeString.length()-1; i>=0; i--) {
//			revString = revString + palindromeString.charAt(i);
//		}
//		if(revString.equals(palindromeString)) {
//			System.out.println("It is a palindrome ");
//		}
//		else {
//			System.out.println("It is not a palindrome ");
//		}
		
//		System.out.println("Ente the value for check : ");
//		int primenumber = inScanner.nextInt();
//		boolean ans = primeOrNot(primenumber);
//		System.out.println(ans);
//	}
//	static boolean primeOrNot(int value) {
//		if(value <= 1) {
//			return false;
//		}
//		for(int i = 2; i < value; i++) {
//			if(value % i == 0) {
//				return false;
//			}
//		}
//		return true;	
		int armstronNumber = inScanner.nextInt();
		int originalNumber = armstronNumber;
		int sum = 0;
		while(armstronNumber > 0) {
			int remainder = armstronNumber %10;
			armstronNumber = armstronNumber/10;
			sum = sum + remainder*remainder*remainder;
		}
		if(originalNumber == sum) {
			System.out.println("Arms");
		}
		else {
			System.out.println("Not arms");
		}
	}
}
