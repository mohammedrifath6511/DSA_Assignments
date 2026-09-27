package Reference;

public class Fibonacci {

	public static void main(String[] args) {
		
		int a = 0;
		int b = 1;
		int c = 0;
		int fibovalue = 6;
		
		for(int i=1; i<=fibovalue; i++) {
			c = a+b;
			a = b;
			b = c;
		}
		System.out.println(c);

	}

}
