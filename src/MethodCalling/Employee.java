package MethodCalling;

public class Employee {

	String name;
	int age;

	public void sendMail() {
		System.out.println("send mail method");
	}

	public static void getMail(Employee e2) {
		System.out.println("get mail method");
		System.out.println(e2.name);
		System.out.println(e2.age);
		e2.sendMail();

		e2.name = "Peter";
		e2.age = 30;
		
	}

	public static void main(String[] args) {
		
		int num = 10;//local var

		Employee e1 = new Employee();
		e1.name = "Tom";
		e1.age = 20;
		
		Employee.getMail(e1);// call by reference

		System.out.println(e1.name);
		System.out.println(e1.age);

		//static method/var: using the classname
		//non static method/var: use the object reference name
		
		
		
		
	}

}