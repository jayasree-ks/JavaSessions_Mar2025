package Assignments;

public class ANDOROperators {

	public static void main(String[] args) {
		
	//1. Write a program to check if a person is eligible to vote
    // 18 or older , must be a citizen 
		
		
		int age=20;
		boolean isCitizen = true;
		
		if( age>=18 && isCitizen){
			System.out.println("Eligible to vote ");			
		}
		else {
			System.out.println("Not eligible to vote");
		}
		
		
		if( age>=18 & isCitizen){
			System.out.println("Eligible to vote ");			
		}
		else {
			System.out.println("Not eligible to vote");
		}
		
		
		
		//2. Login Check 
		//Assume two boolean values 
		boolean isUserNameCorrect = true;
        boolean isPasswordCorrect = false;
        
        if(isUserNameCorrect&&isPasswordCorrect ) {
        	System.out.println("Login is successful");
        }
        else {
        	System.out.println("Login is unsuccessful");
        }
		
        if (isUserNameCorrect || isPasswordCorrect ) {
        	System.out.println("Atleast one credential is correct");
        }
        else {
        	System.out.println("both credentials are incorrect");
        }
        
        
       //3. Discount Eligibility
        
        boolean isPremiumMember = true;
        int totalPurchaseAmount = 1000;
        
        if (totalPurchaseAmount>1000 || isPremiumMember) {
        	System.out.println("Discount is applicable");
        }
        else {
        	System.out.println("no discount");
        }
        	
	}

}
