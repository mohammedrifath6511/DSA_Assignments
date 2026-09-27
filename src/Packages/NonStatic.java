package Packages;



public class NonStatic {
	public static void main(String[] args) {
		System.out.println("hi");
		NonStatic objNonStatic = new NonStatic();
		objNonStatic.bus();
	}
	
	void bus() {
		System.out.println("no to travel in bus!! ");
	}


}


	