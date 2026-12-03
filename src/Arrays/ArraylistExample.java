package Arrays;

import java.util.LinkedList;
import java.util.Queue;


public class ArraylistExample {
	public static void main(String[] args) {
		// ArrayList is collection framework which is used for n number of values without specifying the size of an array
		// We have to use a wrapper class or object inside a collection framework because collection is a group of object we can't able to use a primitive data type in collections
		// And in collections we can able to get many methods like add, contains, etc ......
		Queue<String> queue = new LinkedList<String>();
		queue.add("rifath");
		queue.add("dravid");
		queue.add("rifath");
		queue.add("dani");
		queue.poll();
		System.out.println(queue);
	}
}
