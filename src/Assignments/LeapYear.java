package Assignments;

import java.util.Scanner;

public class LeapYear {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter the year to check if it's leap year or not: ");
		int year = scanner.nextInt();
		
		if(year % 400 == 0) {
			System.out.println("yes");
		}
		else {
			System.out.println("no");
		}
	}
}
