package Assignments;

import java.util.Scanner;

import javax.swing.plaf.synth.SynthScrollBarUI;

public class MethodAssignment {
	
	//1.Write a program to print the addition/subtraction/division/multiplication of two numbers entered by user by defining your own method
	
/*	public void calculator(int a, int b) {
		
		int sum = a+b;	
		System.out.println(sum);
		
		int sub=a-b;
		System.out.println(sub);
		
		int product = a*b;
	    System.out.println(product);
		
		int div= a/b;
		System.out.println(div);
		
	}

	public static void main(String[] args) {
		MethodAssignment obj = new MethodAssignment();
		obj.calculator(25,5);
		
	
	}*/
	
	//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
	
	/*public static double add(double a, double b) {
		return a+b;		
		
	}
	
	public static double subtract (double a, double b) {
		return a-b;		
		
	}
	
	public static double multiply (double a, double b) {
		return a*b;		
		
	}
	
	public static double divide (double a, double b) {
		return a/b;		
		
	}
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("enter first number");
		double num1 = scan.nextDouble();
		
		System.out.println("enter second number");
		double num2 = scan.nextDouble();
		
		
		System.out.println("Addition"+  add(num1,num2));
		System.out.println("Subtraction"+  subtract(num1,num2));
		System.out.println("Multiplication"+  multiply(num1,num2));
		System.out.println("Division"+  divide(num1,num2));
		scan.close();
		
	}*/
	
	
	
	// 2. Define a method that returns the product of two double numbers entered by user.
	
/*	public static double product (double a, double b) {
		return a*b;		
		
	}
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("enter first number");
		double num1 = scan.nextDouble();
		
		System.out.println("enter second number");
		double num2 = scan.nextDouble();
	    
		double result = product(num1, num2);
		System.out.println("Product"+  result);
		scan.close();
	
}*/
	
	
	//3.Write a program to print the circumference and area of a circle of radius entered by user by defining your own method.

//	C=2*3.14*r
//	A = 3.14*r*r
	
	
/*	public static double circumference(double r) {
		return 2*Math.PI*r;
		
	}
	
	public static double area(double r) {
		return Math.PI*Math.pow(r, 2) ;
		
	}

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
	
		System.out.println("enter the radius");
		double radius = scan.nextDouble();
		
		
		System.out.println("circumference "+ circumference(radius));
		System.out.println("area"+ area(radius));
		
		
	}	*/
	
//4.Define two methods to print the maximum and the minimum number respectively among three numbers entered by user.
	
/*	public static double maxNumber(double a, double b, double c) {
		if (a>b && a>c) {
			return a;
		}
			else if (b>c)
				return b;
		
				else return c;			
			
		}
	
	public static double minNumber(double a, double b, double c) {
		if (a<b && a<c) {
			return a;
		}
			else if (b<c)
				return b;
		
				else return c;			
			
		}
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
	
		System.out.println("enter the 3 number");
		double num1 = scan.nextDouble();
		double num2 = scan.nextDouble();
		double num3 = scan.nextDouble();
		
		System.out.println("Maximum Number is " + maxNumber(num1, num2, num3));
		System.out.println("Minimum Number is " + minNumber(num1, num2, num3));
		
	}*/
	
	//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
	/*
	    // Method to find the maximum among three numbers
	    public static double getMax(double a, double b, double c) {
	        return Math.max(a, Math.max(b, c));
	    }

	    // Method to find the minimum among three numbers
	    public static double getMin(double a, double b, double c) {
	        return Math.min(a, Math.min(b, c));
	    }

	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        // Get user input
	        System.out.print("Enter first number: ");
	        double num1 = scanner.nextDouble();

	        System.out.print("Enter second number: ");
	        double num2 = scanner.nextDouble();

	        System.out.print("Enter third number: ");
	        double num3 = scanner.nextDouble();

	        // Call methods and print results
	        System.out.println("Maximum number: " + getMax(num1, num2, num3));
	        System.out.println("Minimum number: " + getMin(num1, num2, num3));

	        scanner.close();
	    }
	}*/
	
	
	//5. Def﻿ine a program to find out whether a given number is even or odd - return true/false
	
/*	public static boolean isEven (int num) {		
    return num % 2 == 0;
		
	}
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
	
        System.out.print("Enter first number: ");
        int num = scanner.nextInt();
        
       if( isEven(num)) {;
       System.out.println("NUm is even");
       }
       else {
    	   System.out.println("num is odd");
       }
	
    }*/
	
	
	
//	6. A person is eligible to vote if his/her age is greater than or equal to 18. Define a method to find out if he/she is eligible to﻿ vote. - return true/false
	
/*	public static boolean isEligibleToVote (int age) {		
	    return age>=18;
	      		
		}
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
		
	        System.out.print("Enter age: ");
	        int age = scanner.nextInt();
	        
	        if (isEligibleToVote(age)){
	 	   
	 		   System.out.println("eligible to vote");
	 	   }
	 	   else {
	 		   System.out.println("not eligible to vote");
	 	   }
	
	    }	*/
	
	
	
//7. Write a program which will ask the user to enter his/her marks (out of 100). Define a method that will display grades according to the marks entered as below:

/*Marks        Grade
91-100         AA
81-90          AB
71-80          BB
61-70          BC
51-60          CD
41-50          DD
<=40          */
	
	public static String getGrade(int marks) {	
		   if (marks >= 91 && marks <= 100) {
	            return "AA";
	        } else if (marks >= 81 && marks <= 90) {
	            return "AB";
	        } else if (marks >= 71 && marks <= 80) {
	            return "BB";
	        } else if (marks >= 61 && marks <= 70) {
	            return "BC";
	        } else if (marks >= 51 && marks <= 60) {
	            return "CD";
	        } else if (marks >= 41 && marks <= 50) {
	            return "DD";
	        } else {
	            return "Fail";
	        }
	    }
	
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter marks: ");
        int mark = scanner.nextInt();
        
        if(mark<0 || mark>100) {
        	System.out.println("Mark is invalid");
        }
        else
        {
        	System.out.println(getGrade(mark));
        }
        
        	
        }
        
	
}
