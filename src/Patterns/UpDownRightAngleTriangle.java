package Patterns;

import java.util.Scanner;

public class UpDownRightAngleTriangle {
	public static void main(String[] args) {
		Scanner iScanner = new Scanner(System.in);
		int n = iScanner.nextInt();
		for(int i=0; i<n; i++) {
			for(int j=0; j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		for(int i=0; i<n; i++) {
			for(int j=0; j<n-i-1;j++) {
				System.out.print("* ");
			}
			
			System.out.println();
		}
	}
}

