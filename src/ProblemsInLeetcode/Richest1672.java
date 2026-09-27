package ProblemsInLeetcode;

public class Richest1672 {
	public static void main(String[] args) {
		int[][] accounts = {
				{1,5,20,22},
				{7,3},
				{3,5,7,11}
		};
		int ans = richestWeath(accounts);
		System.out.println(ans);
	}
	
	static int richestWeath(int[][] arrs) {
		int min = 0;
		for(int row=0; row<arrs.length; row++) {
			int sum = 0;
			for(int col=0;col <arrs[row].length;col++) { 
					sum += arrs[row][col]; // 6
			}
			if(sum > min) { // 7
				min = sum;
			}
		}
		return min;
	}
}


