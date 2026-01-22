package Col2;

import java.util.HashMap;

public class Lms {

	public static void main(String[] args) {
	HashMap<Integer,String>lms=new HashMap<>();
	lms.put(5, "Ajay");
	lms.put(8, "Varun");
	lms.put(10, "Akash");
	lms.put(4, "Harish");
	lms.put(19, "Arun");
	System.out.println(lms);
	lms.remove(5);
	System.out.println(lms);
	System.out.println(lms.keySet());
	
	System.out.println(lms.values());
	lms.replace(19,	"Praveen");
	System.out.println(lms);
	System.out.println(lms.values());
	System.out.println("(((((((((((((");
	lms.keySet().forEach(x->System.out.println(x));
	lms.keySet().forEach(x->System.out.println(x+" "+lms.get(x))); 
	
	
	lms.values().forEach(y->System.out.println(y));
	lms.forEach((x,y)->System.out.println(x+" "+y));
	
	System.out.println();
	for(Integer x:lms.keySet()) {
		System.out.println(x);
	}
	for(String y:lms.values()) {
		System.out.println(y);
	}
	System.out.println("///////////////////////////////////");
	  String max="";
	for(String y:lms.values()) {
		if(max.length()<y.length()) {
			max=y;
			 
		}
	}
		System.out.println(max);     
		
//		String max1=lms.get(8);  
//		for(Integer z:lms.keySet()) {
//			if(max1.length()<lms.get(z).length()) {         ///instead of max1.length use lms.get(max).length()<lms.get(z).length()
//				max1=lms.get(z);
//			}
//		}
//		System.out.println(max1);
		
	lms.keySet().forEach(x->System.out.println(lms.get(x).charAt(lms.get(x).length()-1)));
	System.out.println("******************");
	lms.values().forEach(x->System.out.println(x.charAt(x.length()-1)));
	System.out.println("+++++++++++++++++++++++++++++++++++++");

	for(Integer x:lms.keySet()) {
			System.out.println(lms.get(x).charAt(lms.get(x).length()-1));
	}
	}	
	
	}


