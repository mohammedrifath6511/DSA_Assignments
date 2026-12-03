package Assignments;

import java.util.Scanner;

public class Multiplications {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter the number for multiplication table");
		int number = scanner.nextInt();
		
		for(int i=0; i<5; i++) {
			System.out.println(number*i);
		}
	}
}
