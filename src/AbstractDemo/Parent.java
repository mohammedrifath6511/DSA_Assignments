package AbstractDemo;

public abstract class Parent {

	    String color;

	    // Constructor
	    Parent(String color) {
	        this.color = color;
	    }

	    // Abstract method
	    abstract double area();

	    // Concrete method
	    void getColor() {
	        System.out.println("Color: " + color);
	    }
}

class Circle extends Parent {

    int radius;

    Circle(String color, int radius) {
        super(color);
        this.radius = radius;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}
