package Reference;

import java.util.Scanner;

public class Switchcases {
	public static void main(String[] args) {
		Scanner inScanner = new Scanner(System.in);
//		System.out.println("Enter the age ");
//		int age = inScanner.nextInt();
		
//		switch (age) {
//		case 22: 
//			System.out.println("yeah ur age is correct !! ");
//		
//		case 23: 
//			System.out.println("your age is wrong !! ");
//			break;
//			
//		default: 
//			System.out.println("Could u try a second chance");
//		
//		}
		System.out.println("ENter the month");
		int month = inScanner.nextInt();
		switch (month) {
		
		case 1 -> System.out.println("Jan"); 
		case 2 -> System.out.println("Feb");
		case 3 -> System.out.println("Mar");
		case 4 -> System.out.println("Apr");
		case 5 -> System.out.println("May");
		default -> System.out.println("enter a valid month upto 5 :");
		}
		
	}
}
