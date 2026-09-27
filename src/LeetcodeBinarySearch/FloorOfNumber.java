package LeetcodeBinarySearch;

public class FloorOfNumber {
	public static void main(String[] args) {
		int[] arr = {2,3,4,9,11,14,16,18};
		int floor = 2;
		int ans = floorOfNumber(arr, floor);
		System.out.println(ans);
	}
	
	static int floorOfNumber(int[] arr, int floor) {
		int s = 0;
		int e = arr.length-1;
		while(s<=e) {
			int mid = s + (e-s) /2;
			if(arr[mid] > floor) {
				e = mid-1;
			}
			else if(arr[mid] < floor) {
				s = mid +1;
			}
			else {
				return mid;
			}
		}
		return arr[e];
	}
}
