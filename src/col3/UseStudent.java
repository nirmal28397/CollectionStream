package col3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class UseStudent {

	public static void main(String[] args) {
		
     Student s1=new Student("Ajay",1901,"Maths",20,"Male",true);
     Student s2=new Student ("Anitha",2001,"English",18,"Female",false);
     Student s3=new Student("Vijay",1902,"Physics",22,"Male",true);
     Student s4=new Student ("Shobana",2002,"Chemistry",19,"Female",false);
     Student s5=new Student ("Ram",1903,"History",23,"Male",true);
     Student s6=new Student ("Gulsam",2003,"Botony",17,"Female",false); 
     
     ArrayList<Student> stud=new ArrayList<>();
     stud.add(s1);
     stud.add(s2);
     stud.add(s3);
     stud.add(s4);
     stud.add(s5); 
     stud.add(s6);
     List<Student>obj=stud.stream().filter(x->x.getSubject().length()>2).collect(Collectors.toList());
      
     obj.forEach(x->System.out.println(x));
     System.out.println("***************");
     for(Student x:obj) {
    	 System.out.println(x);
     }
	 System.out.println("------------------");

     for(int i=0;i<obj.size();i++) {   
    	 System.out.println(obj.get(i));
     }
    	 System.out.println("---------------SummingInt-----------------");
    	 Integer SummingInt=stud.stream().collect(Collectors.summingInt(x->x.getAge()));
    	 System.out.println(SummingInt);
    	 System.out.println("----------------Grouping-----------");
    	 Map<String,Long>group=stud.stream().collect(Collectors.groupingBy(x->x.getGender(),Collectors.counting()));
    	 System.out.println(group);
     	 System.out.println("-------ToSet or toList");
//    	 Map<Integer,Student>roll=stud.stream().collect(Collectors.toMap(x->x. y->y));
//  	 System.out.println(roll);
     	// stud.forEach(x->System.out.println("reporttttttttttt"+x.getClass().getName()));
    	 System.out.println("----merge and FlatMap----------");  
    	 List<Integer>num1=Arrays.asList(14,58,9,8,6);
    	 List<Integer>num2=Arrays.asList(55,88,66,22); 
    	 List<List<Integer>>merge=Arrays.asList(num1,num2);
    	 System.out.println(merge+"flatMap");
    	 List<Integer>Fm=merge.stream().flatMap(x->x.stream()).collect(Collectors.toList()); 
    	 System.out.println(Fm);
    	 System.out.println("-----------AnyMatch--------------");
    	 boolean b=stud.stream().anyMatch(x->x.getSubject().startsWith("S"));
    	 System.out.println(b); 
    	 Student findFirst=stud.stream().filter(x->x.getSubject().length()>4).findFirst().get();
    	 System.out.println(findFirst);
    	 System.out.println("-------FindFirst------------");
    	 List<Student>s=stud.stream().sorted(Comparator.comparing(Student::getAge).reversed()).skip(1).limit(1).collect(Collectors.toList());
    	 System.out.println(s);
    	 System.out.println("-----SecondMaxObject----------");
    	List < Student> se=stud.stream().sorted(Comparator.comparing(Student::getRollNo).reversed()).skip(1).limit(1).collect(Collectors.toList());
    	System.out.println(se);
    	System.out.println("----------ObjectMAX-----------");
    	Student sm=stud.stream().max(Comparator.comparing(Student::getAge)).get();
    	System.out.println(sm);
        Integer a1=stud.stream().map(x->x.getAge()).min(Comparable::compareTo).get();
        System.out.println(a1);
        System.out.println("-------min individual---------");
        List<Student>change=stud.stream().filter(x->x.getAge()>20).peek(x->x.setRollNo(x.getRollNo()+x.getRollNo()+5000)).collect(Collectors.toList());
        System.out.println(change);
	}
 
}

class Student {
	private String Name;
	private	int rollNo;
	private String subject;
	private int age;
	private String gender;
	private	boolean isMale;
	public Student(String name,int rollNo,String subject,int age,String gender,boolean isMale) {
		super();
		Name = name;
		this.rollNo = rollNo;
		this.subject = subject;
		this.age = age;
		this.gender = gender;
		this.isMale = isMale;
	}
	public Object getrollNo() {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public String toString() {
		return "Student [Name=" + Name + ", rollNo=" + rollNo + ", subject=" + subject + ", age=" + age + ", gender="
				+ gender + ", isMale=" + isMale + "]";
	}
	public String getName() {
		return Name;
	}
	public void setName(String Name) {
		this.Name = Name;
	}
	public int getRollNo() {
		return rollNo;
	}
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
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
	public boolean isMale() {
		return isMale;
	}
	public void setMale(boolean isMale) {
		this.isMale = isMale;
	}
	
	
}
