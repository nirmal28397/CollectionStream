package col3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Patient {
	private String name;
	private int age;
	private String gender;
	private String cause;
	private boolean isAdmitted;
	private int fee;
	
	public Patient(String name, int age, String gender, String cause, boolean isAdmitted, int fee) {
		super();
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.cause = cause;
		this.isAdmitted = isAdmitted;
		this.fee=fee; 
	}
    @Override
    public String toString() {
        return "Name: " + name + ", Age: " + age + ", Gender: " + gender +
               ", Cause: " + cause + ", Admitted: " + isAdmitted + ", Fee: " + fee;
    }
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getCause() {
		return cause;
	}
	public void setCause(String cause) {
		this.cause = cause;
	}
	public boolean isAdmitted() {
		return isAdmitted;
	}
	public void setAdmitted(boolean isAdmitted) {
		this.isAdmitted = isAdmitted;
	}
	public int getFee() {
		return fee;
	}
	public void setFee(int fee) {
		this.fee = fee;
	}
	
}

public class UsePatient {
	public  static void main (String []args) {
		
		Patient p1  = new Patient("Nirmal", 25, "Male", "Fever", true, 5000);
		Patient p2  = new Patient("Aarav", 22, "Male", "Fracture", true, 12000);
		Patient p3  = new Patient("Meera", 24, "Female", "Allergy", false, 3000);
		Patient p4  = new Patient("Krishnan", 30, "Male", "Checkup", true, 7000);
		Patient p5  = new Patient("Diya", 21, "Female", "Infection", true, 6500);
		Patient p6  = new Patient("Rohan", 23, "Male", "Accident", false, 15000);
		Patient p7  = new Patient("Ananya", 26, "Female", "Migraine", true, 4500);

     List<Patient>pat=new ArrayList<>();  
                  pat.add(p1);
                  pat.add(p2);
                  pat.add(p3);
                  pat.add(p4);
                  pat.add(p5);
                  pat.add(p6);
                  pat.add(p7);
       List<Patient>e=pat.stream().collect(Collectors.toList());
       System.out.println(e);
       List<Patient>id=pat.stream().filter(x->x.getFee()>=10000 && x.getFee()<=15000).collect(Collectors.toList());
       System.out.println(id);
       long count =pat.stream().count();
       System.out.println(count);
       Patient max=pat.stream().max(Comparator.comparing(Patient::getFee)).get();
       System.out.println(max);
       Integer max1=pat.stream().map(x->x.getFee()).max(Comparable::compareTo).get();
       System.out.println(max1);
       Integer mn = pat.stream().map(x->x.getFee()).min(Comparable::compareTo).get();
       System.out.println(mn);
       Patient minfee = pat.stream().min(Comparator.comparing(Patient::getFee)).get();
       System.out.println(minfee);
       List<Patient> minfee1 = pat.stream().sorted(Comparator.comparing(Patient::getFee).reversed()).skip(1).limit(2 ).toList();
       System.out.println(minfee1+"hhhhhhhhhhhhhhhhhhhh"); 
       minfee1.forEach(x-> System.out.println(x));
       Patient p=pat.stream().filter(x->x.getName().contains("a")).findFirst().get();
       System.out.println(p+"findfirst");
       Map<String,Long> sl=pat.stream().collect(Collectors.groupingBy(x->x.getGender(),Collectors.counting()));
       System.out.println(sl);
       ArrayList<Integer>a1=new ArrayList<>();
       List<Integer>a=Arrays.asList(10,5,8,6,52,8);
       System.out.println(a);
       List<Integer>b=Arrays.asList(88,55,9,6,5);
       System.out.println(b);
       List<List<Integer>>m=Arrays.asList(a,b);
       System.out.println(m);
       List<Integer>merge=m.stream().flatMap(x->x.stream()).toList();
       System.out.println(merge); 
       
      Integer SummingInt=merge.stream().collect(Collectors.summingInt(x->x));
      System.out.println(SummingInt);
      IntSummaryStatistics IsS=pat.stream().collect(Collectors.summarizingInt(x->x.getFee()));
    		  System.out.println(IsS);
    Map<Integer,Patient>m1=pat.stream().collect(Collectors.toMap(x->x.getFee(), y->y));
    System.out.println(m1+" mapppp");
    m1.forEach((x,y)-> System.out.println(x+" "+y));
    List<Patient>discount=pat.stream().filter(x->x.getAge()>25).peek(x->x.setFee(x.getFee()-x.getFee()*30/100)).collect(Collectors.toList());
    System.out.println(discount); 
    discount.forEach(x->System.out.println(x));
    
    
       
       
       
       
       
       
	} 
}
