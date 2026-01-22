package col3;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class Ex1 {
	public static void main(String[] args) {
		int[] a= {1,3,4,56,67}; 
		Integer[] b= {23,56,867,981};
		Integer z=Arrays.asList(b).stream().max(Comparable::compareTo).get();
		System.out.println(z);
	 	int c=Arrays.stream(a).max().getAsInt();
	 	System.out.println(c);
	 	String v="Java is a fun and java is a programn";
		String[] u=v.split(" ");
		Map<String,Long> fg=Arrays.stream(u).collect(Collectors.groupingBy( x -> x,Collectors.counting()));
		System.out.println(fg);	
	}
} 