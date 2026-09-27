package Arrays;

import java.util.Arrays;

public class Twodimentional {
	public static void main(String[] args) {
		int[][] arr2d = {
				{1,2,3},
				{4,5},
				{6,7,8,9}
		};
		arr2d[0][1] = 10;
		
//		for(int row = 0; row<arr2d.length; row++) {
//			for(int col =0; col<arr2d[row].length; col++) {
//				System.out.print(arr2d[row][col] + " ");
//			}
//			System.out.println();
//		}
		System.out.println(arr2d[0]);
		for(int[] arr : arr2d) {
			System.out.println(Arrays.toString(arr));
		}
	}
}
