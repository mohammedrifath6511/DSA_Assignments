package InheritancePackage;

public class Petrol extends Engine{
	
	int kileMeter;

	@Override
	void mileage(int kileMeter) {
		this.kileMeter = kileMeter;
	}

}
