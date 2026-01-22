package col3;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Streams {

	public static void main(String[] args) {
		String dupli="programming";
		Character a=dupli.chars().mapToObj(x->(char)(x)).collect(Collectors.groupingBy(x->x,Collectors.counting())).entrySet().stream().filter(x->x.getValue()>1).map(x->x.getKey())
				.findFirst().orElse(null); 
		System.out.println(a);
		Map<Character,Long> a1=dupli.chars().mapToObj(x->(char)(x)).collect(Collectors.groupingBy(x->x,Collectors.counting())).entrySet().stream().filter(x->x.getValue()>1)
				.collect(Collectors.toMap(x->x.getKey(), x->x.getValue()));
		System.out.println(a1);
		int b=9;     
		boolean a2=b>1 && IntStream.rangeClosed(2, (int)Math.sqrt(b)).noneMatch(x->b%x==0);
		System.out.println(a2);  
		List<Integer> b1=IntStream.rangeClosed(2,100).boxed().filter(x->IntStream.rangeClosed(2, (int)Math.sqrt(x)).noneMatch(i->x%i==0)).collect(Collectors.toList());
		System.out.println(b1); 
		int a3=153;    
		int len=String.valueOf(a3).length();  
		boolean a4=String.valueOf(a3).chars().map(x->(int)Math.pow(x-'0', len)).sum()==a3;
		System.out.println(a4); 
		
		String s="java is a programming language and programming is fun";
		Map<String,Long>dup=Arrays.stream(s.split(" ")).collect(Collectors.groupingBy(x->x,Collectors.counting()));
		System.out.println(dup);
		dup.forEach((k,v)->{
			if(v>1) { 
				System.out.println(k+" "+v+"  Duplicate");
			}
		});
		System.out.println("-----------------------------------");
		dup.forEach((k,v)->{
			if(v>=1) {
				System.out.println(k+" "+v+"  non-duplicate");
			}
		});          
		System.out.println("-----------------------------------");
		dup.forEach((k,v)->{ 
			if(v==1) {
				System.out.println(k+" "+v+"  unique  ");
			}
		});
            
	}
}
   
    