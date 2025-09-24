package Collection2209;

import java.util.ArrayList;
import java.util.List;

//4. Write a program to get the element at index 2 from an ArrayList.
public class QB4 {

	public static void main(String[] args) {
		 
		List<String> colour = new ArrayList<String>();
		
		colour.add("Orange");
		colour.add("Red");
		colour.add("Black");
		colour.add("White");
		colour.add("Pink");
		
		System.out.println("ArrayList : " +colour);
		
		String ele = colour.get(2);
		
		System.out.println("element at index 2 " +ele);
	}
}
