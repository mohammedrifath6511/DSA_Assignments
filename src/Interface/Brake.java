package Interface;

public interface Brake {
	
	void brake();
	void brakeOil();
	
	default void maxBreakOil() {
		System.out.println("Brake Oil should be in maximum level always, bfore long drive");
	}
	
}
