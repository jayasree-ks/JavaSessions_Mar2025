package ConstructorAssignments;

public class Person {
	
	String name;
	int age;
	char gender;
	double height;
	
//Create a constructor for the Person class that takes in the name, age, gender, and height as parameters and initializes the instance variables.
	/*
	public Person(String name, int age, char gender, double height) {
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.height = height;
	}
	*/


//Create a main method that creates two instances of the Person class using the constructor and prints out their information.
	
	public Person(String name, int age) {
		this.name= name;
		this.age = age;
	}
		
	
	public Person(String name, char gender, double height) {
		this.name= name;
		this.gender = gender;
		this.height = height;
	}

	
	
	public static void main(String[] args) {
	
		Person pobj = new Person ("Jaya", 40);
		System.out.println(pobj.name +" " + pobj.age);
		
       Person pobj1 = new Person("jaya", 'F', 153.3);
       System.out.println(pobj1.name +" "+ pobj1.gender +" "+ pobj1.height );
		

	}

}
