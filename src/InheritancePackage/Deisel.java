package InheritancePackage;

public class Deisel extends Engine{
	
	int kileMeter;
	@Override
	void mileage(int kileMeter) {
		this.kileMeter = kileMeter;
	}
	
	void display() {
		System.out.println("I am in Deisel engine ");
	}
}
