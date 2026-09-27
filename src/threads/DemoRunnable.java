package threads;

public class DemoRunnable implements Runnable{
	public static void main(String[] args) {
		DemoRunnable demoRunnable = new DemoRunnable();
		Thread thread = new Thread(demoRunnable);
		System.out.println(thread.getState());
		thread.start();
		System.out.println(thread.getState());
	}

	@Override
	public void run() {
		for(int i=0; i<10; i++) {
			System.out.println(i);
		}
	}
}
