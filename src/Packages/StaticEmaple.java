package Packages;



public class StaticEmaple {
	public static void main(String[] args) {
		Animal lionAnimal = new Animal(14, "king of the forest" , "Africa", "");
		Animal tigerAnimal = new Animal(12, "enemy of lion", "Chennai", "");
		System.out.println(lionAnimal.age);
		System.out.println(tigerAnimal.placeString);
		System.out.println(Animal.locationString);
		
	}
}


class Animal{
	
	int age;
	String nameString;
	String placeString;
	final static String locationString = "JUNGLE !!";
	
	Animal(int age, String name, String place, String locaString) {
		this.nameString = name;
		this.age = age;
		this.placeString = place;
		
	
	}
}
