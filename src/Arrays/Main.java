package Arrays;

public class Main {
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5};
		int target = 10;
		System.out.println(searchElement(arr, target));
	}
	
	static int searchElement(int[]arr, int tar) {
		for(int i=0; i<arr.length; i++) {
			if(arr[i]== tar) {
				return i;
			}
		}
		return -1;
	}
}
