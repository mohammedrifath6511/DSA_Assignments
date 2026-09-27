package Polymorphism;

public class Main {
	public static void main(String[] args) {
		School stdStudent1 = new Student1();
		School.student();
	}
}

class School{
	
	static void student() {
		System.out.println("Total student of class school is 1400");
	}
}

class Student1 extends School{
	
	// this student method does not override the school class method..
	// because static keyword is depends on the class not on the object... 
	
	static void student() {
		System.out.println("Hey, I am from class A");
	}
}

