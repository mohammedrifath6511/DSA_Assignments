package ProblemsInLeetcode;

import java.util.Arrays;

public class TwoSum1 {
	public static void main(String[] args) {
		int[] nums = {2,7,11,15}; 
		int target = 100;
		int[] answer = twosum(nums, target);
		System.out.println(Arrays.toString(answer));
	}
	
	static int[] twosum(int[] arr, int target) {
		for(int i=0; i<arr.length;i++) {
			for(int j=i+1; j<arr.length; j++) {
				if(arr[i]+arr[j]==target) {
					return new int[]{i,j};
				}
			}
		}
		return new int[] {-1,-1};
	}	
}