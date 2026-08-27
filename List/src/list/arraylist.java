package list;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class arraylist {

	public static void main(String[] args) {
		
		//---create arraylist-----
		List<String> names=  new ArrayList<>();
		names.add("Muni");
		names.add(0, "SN");
		names.addAll(List.of("Raju","Gownori"));
		System.out.println(names);
		
		//---- retrive data----
		
		System.out.println(names.get(3));
		System.out.println(names.size());
		
		
		//--- reading through loop--
		for(String name:names) {
			System.out.println(name);
			
		}
		
		
		//--- update list--
		names.set(0, "king");
		
		// --- sort the list---
		
		Collections.sort(names);
		
		System.out.println("--- Sorted list----");
		for(String name:names) {
			System.out.println(name);
			
		}
		
		System.out.println("--- above Sorted list----");
		//-- reverse the list --
		Collections.reverse(names);
		
		for(String name:names) {
			System.out.println(name);
			
		}
		System.out.println(names);
	}

}
