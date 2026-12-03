package nestedInterface;

import nestedInterface.A.NestedInterface;


public class Main {

	public static void main(String[] args) {
		NestedInterface b = new B();
		System.out.println(b.value(10));
	}

}
