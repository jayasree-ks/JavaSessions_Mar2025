package ConstructorAssignments;

public class Employee {
	
	int id;
	String name;
	double salary;
	
	//Create a constructor for the Employee class that takes in the id, name, and salary as parameters and initializes the instance variables.
	public Employee(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	//Create getter methods for each of the instance variables.	
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public double getSalary() {
		return salary;
	}
	
	public void setSalary(double salary) {
		this.salary = salary;
}


	//Create a main method that creates an instance of the Employee class using the constructor, prints out the employee's information using the getter methods, and gives the employee a 10% raise using the setter method for the salary instance variable.
	public static void main(String[] args) {
		Employee emp = new Employee(1234, "Jayasree", 1000);
		System.out.println(emp.getId()+ emp.getName()+emp.getSalary());
		
		double newSal = emp.getSalary()+ emp.getSalary()*10/100;
		emp.setSalary(newSal);
		System.out.println(emp.getSalary());
	}
	   

}

