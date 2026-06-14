package basicJava;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Singleton {

	public static void main(String[] args) {
		List<Integer> num = Arrays.asList(4,5,6,7,8);
	Stream<Integer> data=	num.stream();
		
		num.forEach(n -> System.out.println(n));
	}
}