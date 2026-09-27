package Reference;

import java.util.Scanner;

public class SwitchStatement {
	public static void main(String[] args) {
		System.out.println("enter the value from 1 to 7");
		Scanner scanner = new Scanner(System.in);
		int day = scanner.nextInt();
		
		switch(day) {
		
		case 1: 
			System.out.println("Monday");
			break;
		case 2: 
			System.out.println("Tuesday");
			break;
		case 3: 
			System.out.println("Wednesday");
			break;
		case 4: 
			System.out.println("Thursday");
		default:
			System.out.println("weekend");
		}
		
	}
}
