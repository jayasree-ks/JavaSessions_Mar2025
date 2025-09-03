package Assignments;

public class ArithmeticOperations {

	public static void main(String[] args) {
//		double d = 1.5, D = 2.5;
//
//       System.out.println(d++ + ++D);   //5.0
	
	
//	  char ch = 'A';     
//
//      System.out.println(++ch);  //B
      
      
//      int chr = 'A';//65
//
//      System.out.println(chr++);//65
      
      
      
//     int a=1;
//     a = a++ + ++a * --a - a--; //(2 + 3) * (2-1) -->  //5
//     System.out.println(a);
     
//     int m = 0, n = 0;
//     int p = --m * --n * n-- * m--;   //-1*-1 * 1*1  -->1
//     System.out.println(p);
      
     
//      int i=19, j=29, k;
//      int m = i-- - j-- - k--;
//      System.out.println("i="+i);
//      System.out.println("j="+j);
//      System.out.println("k="+k);
		
		//compilation error as k is not initialized
		
//		int a=1, b=2;
//		System.out.println(--b - ++a + ++b - --a);  //1 - 2 + 2 - 1  -->0
		
		
//		 int i=1, j=2, k=3;
//         int m = i-- - j-- - k--;   //1 - 2 - 3 --> -4
//         System.out.println("i="+i);  //0
//		 System.out.println("j="+j);  //1
//         System.out.println("k="+k);  //2
//         System.out.println("m="+m);  //-4

		
//         boolean b = true;
//         b++;
//         System.out.println(b);
         
         //compilation error , cannot convert boolean to int
		
//		 int i=0;
//		 i = i++ - --i + ++i - i--;    //1 - 0 + 1 - 0  -->0
//	     System.out.println(i);
	     
	     
//	     int a=11, b=22, c;			
//		c = a + b + a++ + b++ + ++a + ++b;   //11 + 22 + 11->12 +22->23 +13 + 24
//		
//			System.out.println("a="+a); //13
//			System.out.println("b="+b);  //24
//			System.out.println("c="+c);  //103

//	     int i = 11;		
//		 i = i++ + ++i;		// 11->12 + 13
//		 System.out.println(i); // 24
	 
		 
		// 1. Write a Java program to add two strings:
       //     Expected Output : Hello Naveen K			

			 String a = "Hello";
			 String b = "Naveen K";				 
			System.out.println(a+" "+b);	
			
		//2. Write a Java program to print the sum of two numbers.
		//	Test Data:  74 + 36  ; Expected Output:110
			byte x= 74; byte y = 36;
		   System.out.println(x+y);
		   
		 //3.Write a Java program to print the division of two numbers.
            int k= 50/3;
		  System.out.println(k); 
		  
		//4. Write a Java program to compute the specified expressions and print the output. Go to the editor.

		   //Test Data:  ((25.5 * 3.5 - 3.5 * 3.5) / (40.5 - 4.5)) 	  Expected Output: 2.138888888888889	  
		   
		    System.out.println((25.5 * 3.5 - 3.5 * 3.5) / (40.5 - 4.5));
		    
		    
		//5. Try to concat "Hello Selenium" with a character 't'.
		    System.out.println("Hello Selenium"+"t");
		    
		//6. Create three int variables having values like : 100, 200, 3400. Add them and concatenate and generate this output String : 
            //"Your Total  amount is. 3700".
		    
		    int p=100; int q=200; int r=3400;
		    System.out.println("Your Total amount is " + (p+q+r));
		    
		//7.Print the ASCII value of the character 'h'.  
		    int ch = 'h';
		    System.out.println(ch);
		    
		 //8.Write a program to add 3 to the ASCII value of the character 'd' and print the equivalent character.
		    char chn = 'd';
		   // char newchar = (char)(chn+3);
		    int newchar = chn+3;
		    		System.out.println(newchar);
		             System.out.println(chn+3); 	
		             
		//9. Write a program to find the square of the number 3.9. 
		      float z = 3.9f;
		      System.out.println(z*z);
		      double sqr = Math.pow(z, 2);
		      System.out.println(sqr);
		      
		      double cube = Math.pow(z, 3);
		      System.out.println(cube);
		      
	    //10.Find the greatest number among the four variables.
		      
		      int u=300; int v=600; int w=1000; int s=200;
		      
		      if( u > v && u > w && u > s) {
		    	   System.out.println("u is the greatest number");
		      }
		      else if (v>w && v>s) {
		    	  System.out.println("v is the greatest number");
		    	  
		      }
		      else if (w>s) {
		    	  System.out.println("w is the greatest number");		    	  
		      }
		      else 
		      {
		    	  System.out.println("s is the greatest number");
		      }
		      
		      
		  //11.difference in sum value of 2 float numbers    
		     System.out.println(0.1+0.2);   //0.30000000000000004  (as part of binary adjustment extra values will be added
		     System.out.println(0.1+0.4);   //0.5   exact binary value after addition
		     
		     
		    
		    
	}
	
	         
	
	    

	    

}
