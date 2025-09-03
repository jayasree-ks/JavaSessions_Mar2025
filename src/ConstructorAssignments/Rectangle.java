package ConstructorAssignments;

public class Rectangle {
	double length;
	double width;
	
	//Create a default constructor for the Rectangle class that sets both the length and width to 0.0.
	public Rectangle() {
			
	}
	//Create a constructor for the Rectangle class that takes in the length and width as parameters and initializes the instance variables.
	
	public Rectangle(double length, double width) {
		this.length = length;
		this.width = width;
	}
	
	
	//Create a method in the Rectangle class named "calculateArea" that returns the area of the rectangle (length * width).
	
	public double calculateArea(double length, double width) {
		
		double area = length*width;
		System.out.println(area);
		return area;
	
		
	}

	//Create a main method that creates two instances of the Rectangle class using both constructors, calculates and prints out their respective areas
	public static void main(String[] args) {
		
		Rectangle rect = new Rectangle();
		double area = rect.length*rect.width;
		System.out.println(area);
		
		
		Rectangle rect1 = new Rectangle(12.22, 15.55);
		double area1 = rect1.length*  rect1.width;
		System.out.println(area1);
		
		rect.calculateArea(12, 20);
	}

}
