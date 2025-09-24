package Collection2209;

import java.util.ArrayList;
import java.util.List;

//3. Write a program to insert an element at the first position of an ArrayList.
public class QB3 {

	public static void main(String[] args) {
	
		List<String> name = new ArrayList<String>();
		
		name.add("America");
		name.add("Russia");
		name.add("China");
		
		System.out.println("Original name list : "+ name);
		
		String newName = "India";
		
		name.add(0 ,newName);
		
	    System.out.println("name list after insert new Name at first position : " + name );
		
	}
}
