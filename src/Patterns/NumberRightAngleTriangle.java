package Patterns;

import java.util.Scanner;

public class NumberRightAngleTriangle {
	public static void main(String[] args) {
		Scanner inScanner = new Scanner(System.in);
		int n = inScanner.nextInt();
		
		for(int i=1; i<n; i++) { 
			for(int j=1; j<=i; j++) {
				System.out.print(j);
			}
			for(int j=i; j<n; j++) {
				System.out.print(" ");
			}
			for(int j=i; j>=i; j--) {
				System.out.print(j);
			}
			System.out.println();
		}
	}
}
