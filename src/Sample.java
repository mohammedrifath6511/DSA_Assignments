public class Sample {		
	public static void main(String[] args) {
	}

}

interface House{
	public final int age=20;
	
	int daysToConstruct();
}

class Kottakuppam implements House{
	int age = 30;
	@Override
	public int daysToConstruct() {
		return 1;
	}
	
	
}


abstract class Human{
	int age;
	String nameString;
	String genderString;
	
	abstract void gender();
}

class Father extends Human{
	int age;
	String nameString;
	String gender;
	@Override
	void gender() {
		System.out.println("male");
		
	}
}

class Mother extends Human{
	int age;
	String nameString;
	// forgot to add the mandatory tag of gender it won't allow to create a class
	//because all human has to be in any one gender right......
	//that's why we are using abstract class to extends the methods and fields we have to include as mandatory.....
	@Override
	void gender() {
		System.out.println("Female");
		
	}
}


