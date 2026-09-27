package Reference;

public class CountNums {
	public static void main(String[] args) {
		int a = 1234402441;
		int count = 0;
		
		
		while(a > 0) {
			int remainder = a%10;
			if (remainder==0) {
				count++;
			}
			a = a/10; 
		}
		System.out.println(count);
	}
}
