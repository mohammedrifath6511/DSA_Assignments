package Arrays;

import java.util.ArrayList;


public class ArraylistExample {
	public static void main(String[] args) {
		// ArrayList is collection framework which is used for n number of values without specifying the size of an array
		// We have to use a wrapper class or object inside a collection framework because collection is a group of object we can't able to use a primitive data type in collections
		// And in collections we can able to get many methods like add, contains, etc ......
		ArrayList<String> nameStrings = new ArrayList<String>(5);
		
		nameStrings.add("rifath");
		nameStrings.add("dravid");
		nameStrings.add("naalu");
		nameStrings.add("sam");
		nameStrings.add("mala");
		nameStrings.add("vicky");
		System.out.println(nameStrings);
		nameStrings.set(2, "rendhu");
		nameStrings.remove(3);
		System.out.println(nameStrings.contains("rendhu"));
		System.out.println(nameStrings);
	}
}
