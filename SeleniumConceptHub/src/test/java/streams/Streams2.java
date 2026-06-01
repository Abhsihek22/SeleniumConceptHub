package streams;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.testng.annotations.Test;



public class Streams2 {

	
@Test
public void StreamFilter()
{
	
	ArrayList<String> names = new ArrayList<String>();
	names.add("Abhijeet");
	names.add("Don");
	names.add("Alekhya");
	names.add("Adam");
	names.add("Rama");
	names.add("Anil");
	names.add("Sanket");
	
	
	// find the names starting with A and print them in sorted order
	
	names.stream().filter(s -> s.startsWith("A")).sorted().forEach(s -> System.out.println(s));
	
	System.out.println("********************");
	//find the names starting with A and print them in sorted order and give first name
	List<String>list=names.stream().filter(s -> s.startsWith("A")).sorted().collect(Collectors.toList());
	System.out.println(list.get(0));
	System.out.println("********************");
	ArrayList<String> result = new ArrayList<String>();
	names.add("Abhijeet");
	names.add("Don");
	names.add("Alekhya");
	names.add("Adam");
	names.add("Rama");
	names.add("Anil");
	names.add("Sanket");
	
	for (String name : names) {
	    if (name.startsWith("A")) {
	        result.add(name);
	    }
	}

	Collections.sort(result);

	if (!result.isEmpty()) {
	    System.out.println(result.get(0));
	}
	
}

}

