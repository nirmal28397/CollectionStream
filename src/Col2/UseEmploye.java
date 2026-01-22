package Col2;

import java.util.HashMap;
import java.util.Iterator;

public class UseEmploye {

	public static void main(String[] args) {
		Student s1=new Student("Ajay",22,"Male",25000,1045);
		Student s2=new Student("Praveen",21,"Male",30000,1025);
		Student s3=new Student("Priya",24,"Female",20000,1235);
		HashMap<Integer,Student>s=new HashMap<>();
		s.put(s1.getid(), s1);
		s.put(s2.getid(), s2);
		s.put(s3.getid(), s3);
		System.out.println(s);
		System.out.println("Key");
		System.out.println(s.keySet());
		System.out.println("Values");
		System.out.println(s.values());
		System.out.println("--------------------------------------");
		s.keySet().forEach(x->System.out.println(x+" "+s.get(x)));
		System.out.println("************");
		for(Integer x:s.keySet()) {
			System.out.println(x);
		}
		
		for(Student y:s.values()) {
			System.out.println(y);
		}
		for(Student x:s.values()) {
			System.out.println(x.getName()); 
		}
		for(Integer x:s.keySet()) {
			System.out.println(s.get(x).getGender());
		}
		System.out.println("888888888888888888888888");
		s.keySet().forEach(x->System.out.println(s.get(x).getSalary()));
		for(Integer y:s.keySet()) {
			if(s.get(y).getGender().equals("Male")) {
				
				System.out.println(s.get(y)); 
				
			}
		}
		System.out.println("*/*/*/*/*/*/*/*/*/*/*/");
		//max salary detail  
		Student max=s.get(s1.getid());
		for(Integer x:s.keySet()) {
//			if(s.get(x).getSalary()>max.getSalary()) {
//				max=s.get(x);
//			}
			if(max.getSalary()<s.get(x).getSalary()) {
				max=s.get(x);
			}
		} 
		System.out.println();
		System.out.println(max);
		///min salary detail
		Student min=s.get(s1.getid());
		for(Integer x:s.keySet()) { 
			if(s.get(x).getSalary()<min.getSalary()) {
				min=s.get(x);
			}
		}
		System.out.println(min+"*************");
		
		
		///Iterator
//	Iterator<Student>emps1=s.values().iterator();
//	while (emps1.hasNext()) {
//	
//		if(emps1.next().getGender()=="Male") {
//	
//	
//		emps1.remove();                                                                                                       
//		}
//	}
//		System.out.println(s);
		System.out.println("********************");
	Iterator<Student>emps1=s.values().iterator();
	while(emps1.hasNext()) {
		if(emps1.next().getAge()>=24) {
			emps1.remove();
		}
	}
	System.out.println(s);
	Iterator<Integer>emps2=s.keySet().iterator();
	while(emps2.hasNext()) {
		int a=emps2.next();
	 	if(s.get(a).getSalary()>25000) {
			emps2.remove();
		}
	}
	System.out.println(s);	
	
	
	}
}

class Student {
	private String name;
	private int age;
	private String gender;
	private int salary;
	private int id;
	public String getName() {
		return name;
	}

	public Student(String name, int age, String gender, int salary, int id) {
		super();
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.salary = salary;
		this.id= id;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", gender=" + gender + ", salary=" + salary + ", ID=" + id
				+ "]";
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
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public int getid() {
		return id;
	}
	public void setExp(int id) {
		this.id = id;
	}
	
	
}
