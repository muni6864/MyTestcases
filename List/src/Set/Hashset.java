package Set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Hashset {

	public static void main(String[] args) {
		
		//
		Set<String> course= new HashSet<>();
		course.add("java");
		course.add("python");
		course.addAll(Set.of("maths","phys"));

		System.out.println("My Added Set");
		System.out.println(course);
		
		System.out.println("Set size=="+course.size());
		
		
		System.out.println("Printing set content inside");
		
		System.out.println(course);
		
		System.out.println("Printing set content inside");
		
		for(String sub:course) {
			System.out.println(sub);
		}
		
		
		System.out.println("-------Update set------");
		
		course.remove("phys");
		
		course.add("Sports");
		
		for(String sub:course) {
			System.out.println(sub);
		}
		
	//
		
		LinkedHashSet<String> city= new LinkedHashSet<>();
		city.addAll(Set.of("Bangalore", "Hydrabadh","Chennai","Telangana"));
		
		for(String cities:city) {
			System.out.println(cities);
		}
		
		city.remove("Telangana");
		city.add("Delhi");
		
		for(String cities:city) {
			System.out.println(cities);
		}
	}

}
