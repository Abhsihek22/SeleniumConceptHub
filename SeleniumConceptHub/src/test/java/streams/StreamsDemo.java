package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.testng.annotations.Test;

public class StreamsDemo {

	@Test

	public void StreamMap() {
		List<String> names = Arrays.asList("Abhijeet", "Don", "Alekhya", "Adam", "Rama");
		names.stream().filter(s -> s.startsWith("A")).sorted().forEach(s -> System.out.println(s));

	}

	@Test
	public void StreamCollect() {
		List<Integer> value1 = Arrays.asList(1, 2, 2, 3, 5, 7, 8, 1, 6);
		//1,2,3,4,5,6,7,8
		//value1.stream().distinct().forEach(s -> System.out.println(s));
		value1.stream().distinct().sorted().forEach(s -> System.out.println(s));
		List<Integer>li=value1.stream().distinct().sorted().collect(Collectors.toList());
		System.out.println(li.get(2));
	}
}
