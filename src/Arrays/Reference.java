package Arrays;

public class Reference {
	public static void main(String[] args) {
		int[] arr = {12,22,14,4,22};
		reverse(arr);
	}
	
	
	static void reverse(int[] revArray) {
		for(int i=0; i<revArray.length-1; i++) {
			for(int j=revArray.length-1; j<0; j--) {
				
			}
			int temp = revArray[i]; // 12
			int last = temp;
		}
		
	}
		
		
		
		
		
		
		
//		max(arr);
//		int answer = maxRange(arr, 0, 4);
//		System.out.println(answer);
	
	
//	static void max(int[]arr) {
//		int count = 0;
//		for(int i=0; i<arr.length; i++) {
//			if(count < arr[i]) {
//				count = arr[i];
//			}
//		}
//		System.out.println(count);
//	}
//	static int maxRange(int[]value, int first, int second) {
//		int max = value[first];
//		for(int i=first+1; i<=second; i++) {
//			int count = 0;
//			if(max == value[i]) {
//				count = count +1;
//				System.out.println(count);
//			}
//			if(max < value[i]) {
//				max = value[i];
//			}
//		}
//		return max;
//	}
	
}
