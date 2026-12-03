package Interface;

public interface Engine {
	void start();
	void stop();
	void acc();
	
	default void maxBreakOil() {
		System.out.println("Engine Oil should be in maximum level always, bfore long drive");
	}
}
