package threads;

public class Newthread {
	public static void main(String[] args) {
		Thread thread = new Thread();
		System.out.println(thread.getState());
	}
}
