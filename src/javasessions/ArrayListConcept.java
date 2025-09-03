package javasessions;

import java.util.ArrayList;

public class ArrayListConcept {

	public static void main(String[] args) {
		
		ArrayList ar = new ArrayList();
		System.out.println(ar.size());
		
		ar.add(100);
		ar.add(200);
		ar.add(300);
		ar.add(400);
		ar.add(500);
		ar.add(12.33);
		System.out.println(ar.size());
		
		ar.remove(5);//index value
		
		System.out.println(ar);
		
		System.out.println(ar.get(0));
		System.out.println(ar.get(6)); //IOBE

	}

}
