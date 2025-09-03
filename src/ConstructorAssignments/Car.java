package ConstructorAssignments;

public class Car {
	
	String make;
	String model;
	int year;
	
	
//Create a constructor for the Car class that takes in the make, model, and year as parameters and initializes the instance variables.
	public Car(String make, String model, int year) {
	
		this.make = make;
		this.model = model;
		this.year = year;
	}

	//Create a default constructor for the Car class that sets the make, model, and year to "Unknown".
	public Car() {		
		
	}

//	Create a main method that creates three instances of the Car class using both constructors and prints out their information.

	public static void main(String[] args) {
		Car car = new Car();
		System.out.println(car.make + car.model+ car.year);
		
		Car car1 = new Car("Toyota", "Rav4", 2023);
		System.out.println(car1.make + car1.model+ car1.year);
		
		Car car2 = new Car("Honda", "Civic", 2010);
		System.out.println(car2.make + car2.model+ car2.year);

	}
	

}
