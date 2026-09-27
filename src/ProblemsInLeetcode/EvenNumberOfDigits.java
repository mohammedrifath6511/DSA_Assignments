package ProblemsInLeetcode;

import java.util.Arrays;

public class EvenNumberOfDigits {
	public static void main(String[] args) {
		int[] nums = {-12,345,11,25,1234,1};
		System.out.println(evenNumberOfDigit(nums));
		
	}
	static int evenNumberOfDigit(int[] number) {
		int count = 0;
		for (int num : number) {
			if(findDigit(num) % 2 == 0) {
				count ++;
			}
		}
		return count;
	}
	static int findDigit(int num1) {
		int digit = 0;
		if(num1 < 0) {
			num1 = num1 *-1;
		}
		if(num1 == 0) {
			System.out.println("0");
		}
		return (int) Math.log10(num1);
//		while(num1 > 0) {
//			num1 = num1 /10;
//			digit ++;
//		}
		
	}
}
