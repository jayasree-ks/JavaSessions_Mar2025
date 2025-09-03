package Assignments;

public class ShortCircuitExample {

	public static void main(String[] args) {
		
		int x=10;
	if (x>5 || printMessage()) {
		System.out.println("condition passed");
		
	}
	if (x>5 | printMessage()) {
		System.out.println("condition passed");
		
	}
	}

	private static boolean printMessage() {
		System.out.println("inside print message");
		return true;
	}

}
