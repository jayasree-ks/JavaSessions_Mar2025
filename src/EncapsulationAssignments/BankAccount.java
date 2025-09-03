package EncapsulationAssignments;

public class BankAccount {

	String accountNumber;
	double balance;
	String owner;

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

//Write a method called "deposit" that takes a double parameter and adds it to the balance

	public void deposit(double amount) {
		balance += amount;
		System.out.println(balance);
	}

//Write a method called "withdraw" that takes a double parameter and subtracts it from the balance.

	public void withdrawal(double amt) {
		balance -= amt;
		System.out.println(balance);
	}

//Write a method called "printStatement" that prints out the account number, owner name, and balance.

	public void printStatement() {
		System.out.println("Account Number: " + accountNumber);
		System.out.println("Owner: " + owner);
		System.out.println("Balance: $" + balance);

	}

//Create an instance of the "BankAccount" class and set its attributes using the setter methods.

	public static void main(String[] args) {
		BankAccount ba = new BankAccount();

		ba.setAccountNumber("123456789");
		ba.setOwner("Alice Pho");
		ba.setBalance(500);

		ba.deposit(200);
		ba.withdrawal(100);
		ba.printStatement();

	}

}
