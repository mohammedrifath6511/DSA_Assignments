package ClassAndObjects;

public class Mainconstructors {

	public static void main(String[] args) {
		Parent parent = new Parent(69, "Rafiullah");
		Parent parent1 = new Parent();
		System.out.println(parent1.age);
		Parent parent2 = new Parent();
		System.out.println(parent2.age);
		System.out.println(parent.nameString);
		System.out.println(parent.age);
		
		Parent sonParent = new Parent(parent);
		System.out.println(sonParent.age);
	}

}

class Parent{
	int age;
	String nameString;
	
	Parent() {
		this(48,"Regi");
		age = 70;
		nameString = "Rafi";
	}
	
	Parent(int age){
		this.age = age;
	}
	
	Parent(int age, String nameString){
		this.age = age;
		this.nameString = nameString;
	}
	
	Parent(Parent son){
		this.age = son.age;
		this.nameString = son.nameString;
		
	}
}


