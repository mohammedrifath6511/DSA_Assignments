package Streams;

import java.util.List;
import java.util.Optional;

public class UsingStream {
	public static void main(String[] args) {
		
		List<Integer> numsIntegers = List.of(1,3,2,5,11,12,39,43,24,8);	
		
		Optional<Integer> sortedvalueStream = numsIntegers.stream()
			.filter(e -> e%2==0)
			.sorted()
			.reduce((t,u) -> t+u);
	
		System.out.println(sortedvalueStream);
		
	}
}
