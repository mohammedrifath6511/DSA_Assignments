package LeetcodeBinarySearch;

public class CeilingNumber {
	public static void main(String[] args) {
		int[] arr = {2,3,5,9,14,16,18};   // 14,16,18 -- 
		int ceiling = 1;
		int ans = ceilingNumber(arr, ceiling);
		System.out.println(ans);
	}
	
	static int ceilingNumber(int[] arr, int target) {
		int s = 0;
		int e = arr.length-1;
		while(s<=e) {
			int mid = s + (e - s) /2;
			if(arr[mid] > target) {
				e = mid -1;
			}
			else if(arr[mid] < target) {
				s = mid +1;
			}
			else {
				return mid;
			}
		}
		return arr[s];
	}
}
