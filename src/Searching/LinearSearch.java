package Searching;

public class LinearSearch {
	public static void main(String[] args) {
		int[] arr = {2,3,1,11,28,90,110,222};
		int target = 1100;
		System.out.println(linearSearch(arr, target));
	}
	
	static int linearSearch(int[] nums, int target) {
		for(int index = 0; index<nums.length; index ++) {
			if(nums[index] == 0) {
				return -1;
			}
			if(nums[index] == target) {
				return index;
			}
		}
		return -1;
	}
}
