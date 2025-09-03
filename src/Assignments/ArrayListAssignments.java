package Assignments;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListAssignments {

	public static void main(String[] args) {
		
		/*1. Write a Java program to create a new array list,

		     add some colors (string) and print out the collection*/		
		
		
		ArrayList<String> ar = new ArrayList<String>();
		ar.add("Yellow");
		ar.add("Blue");
		ar.add("Green");
		ar.add("Red");
		ar.add("Orange");
		
		System.out.println(ar.size());
		System.out.println(ar);		
		
		for(int i=0; i<ar.size();i++)
			System.out.println(ar.get(i));
		
		
		
		/* 2. Write a Java program to insert

		 *  an element into the array list at the first and last positions.*/
		
		ar.add(0,"Black");
	//	ar.add(6,"Brown");
		ar.add(ar.size(), "pink");
		System.out.println(ar);	
		
		
	  /* 3. Write a Java program to retrieve an element 
         * (at a specified index) from a given array list.
	                 */	
		
		System.out.println(ar.get(0));
		System.out.println(ar.get(6));
		
 /* 4. Write a Java program to update specific array 
       * element by given element.
      */	
		ar.set(0, "Brown");
		System.out.println(ar);
		
/* 5. Write a Java program to remove the third 
    * element from a array list. */

		ar.remove(0);
		for(int i=0; i<ar.size(); i++) {
			System.out.println(ar.get(i));
		}
		
/* 6. Write a Java program to search an element in a array list.
   */		
	if (ar.contains("Brown")) {
		System.out.println("Brown is available");
	}
		else 
			System.out.println("Brown is not available");
	
	
	
	/*7. Reverse the array List:
		*/	
	
	ArrayList<String> studentNames = new ArrayList<String>();

      studentNames.add("Varun");

	  studentNames.add("Reena");

	  studentNames.add("Naveen");

	 for(int i=studentNames.size()-1; i>=0; i--){

	 System.out.println(studentNames.get(i));

	 }

	Collections.reverse(studentNames);

	System.out.println(studentNames);
	
 /* 8. Write a Java program to extract a portion of a array list.         

	                 */	
	List<String> list = ar.subList(1, 4) ;

    System.out.println(list);

  /* 10. Write a Java program to empty an array list */



/* 11. Write a Java program to trim the virtual capacity of an

                     *  array list the current list size.
                     */

   ar.trimToSize();

   System.out.println(ar); 
   
   
  /*
  * 12. Write a Java program to print all the elements of a

  *  ArrayList using the position of the elements
*/
   for(int counter = 0; counter<ar.size(); counter++) {

   System.out.println(counter + " "+ ar.get(counter));
    
	}
		
		
	}
}


