package Interface;

public class Car implements Brake, Engine{
	
	@Override
	public void brake() {
		System.out.println("Will apple a normail brake");
		
	}

	@Override
	public void brakeOil() {
		System.out.println("Need to check the break oil before for the long ride");
		
	}

	@Override
	public void start() {
		System.out.println("will start the car using the key");
		
	}

	@Override
	public void stop() {
		System.out.println("will stop the car by pulling the key");
		
	}

	@Override
	public void acc() {
		System.out.println("Car will be move by giving the acceleration");
		
	}

	@Override
	public void maxBreakOil() {
		Engine.super.maxBreakOil();
	}

	
	
}
