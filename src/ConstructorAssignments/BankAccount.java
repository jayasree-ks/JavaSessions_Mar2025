package ConstructorAssignments;

public class BankAccount {
	
	String accountNumber;
	double balance;
	
	//Create a constructor for the BankAccount class that takes in the accountNumber and balance as parameters and initializes the instance variables.
public BankAccount(String accountNumber, double balance) {		
		this.accountNumber = accountNumber;
		this.balance = balance;
	}

//Create a method in the BankAccount class named "deposit" that takes in a double value as a parameter and adds it to the balance instance variable.

public void deposit(double amount) {
    double  newbalance = balance+amount;	
    System.out.println(newbalance); 
}

//Create a method in the BankAccount class named "withdraw" that takes in a double value as a parameter and subtracts it from the balance instance variable.
public void withdrawal(double amt) {
    double  withdrwamt = balance-amt;	
	System.out.println(withdrwamt);	
}

//Create a main method that creates an instance of the BankAccount class using the constructor and performs multiple deposits and withdrawals using the deposit and withdraw methods. Print out the updated balance after each transaction

	public static void main(String[] args) {
		
	BankAccount bk = new BankAccount("101010", 1200.25);
	bk.deposit(1000);
	bk.withdrawal(500);
	bk.deposit(500);
	bk.withdrawal(1700);
	
	
		
	}

	

}
