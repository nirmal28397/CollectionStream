package Col2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Employee {
	public static void main(String[] args) {
		
		Employees e1 = new Employees("Nirmal", 25, 101, "Developer", 60000);
		Employees e2 = new Employees("Aarav", 28, 102, "Tester", 45000);
		Employees e3 = new Employees("Meera", 26, 103, "HR", 50000);
		Employees e4 = new Employees("Krishnan", 30, 104, "Manager", 90000);
		Employees e5 = new Employees("Diya", 27, 105, "Designer", 55000);
		Employees e6 = new Employees("Rohan", 29, 106, "Support", 40000);
		Employees e7 = new Employees("Ananya", 24, 107, "Intern", 20000);	 
		Integer a=5;
		   Integer b=10;
		   System.out.println(a.compareTo(b));
		   String a1="Hello";
		   String b1="World";
		   System.out.println(a1.compareTo(b1)); 
		   	HashMap<Integer,Employees>emp=new HashMap<>();
		   	List<Employees>emp1=new ArrayList<>(); 
		   	emp1.add(e1);
		   	emp1.add(e2);
		   	emp1.add(e3);
		   	emp1.add(e4);
		   	emp1.add(e7);
		   	emp1.add(e6);
		   	emp1.add(e7);
		   	
		   	emp.put(e1.getId(), e1);
		   	emp.put(e2.getId(), e2);
		   	emp.put(e3.getId(), e3);
		   	emp.put(e4.getId(), e4);
		   	emp.put(e5.getId(), e5);
		   	emp.put(e6.getId(), e6);
		   	emp.put(e7.getId(), e7);
		   	
		System.out.println(emp.keySet());
		System.out.println(emp.values());
		
		emp.keySet().forEach(x->System.out.println(x));
		emp.values().forEach(x->System.out.println(x)); 
		emp.keySet().forEach(x->System.out.println(x+" "+emp.get(x)));
		emp.values().forEach(x->System.out.println(x+" "+emp.get(x))); 
		for(Integer x:emp.keySet()) {
		System.out.println(x+" "+emp.get(x)); 
		}
	  	   Employees max=emp.get(e1.getId()); 
		for(Employees e:emp.values()) {
			if(max.getName().length()<e.getName().length()) {
				max=e;
			}
		}
		System.out.println(max);
		Employees min1 = e1;
		System.out.println(min1+"+++++++++++++++++++++++++++++");
		Employees min=emp.get(e1.getId());
		for(Employees e:emp.values()) {
			if(min.getSalary()>e.getSalary()) {
				min=e;
			}
		}
		System.out.println(min+"minnnn");
		Employees max1=emp.get(e1.getId());
			for(Integer x:emp.keySet()) {
				if(max1.getSalary()<emp.get(x).getSalary()) {
					max1=emp.get(x);
				}
			}
			System.out.println(max1); 
			emp.keySet().forEach(x->System.out.println(x+" "+emp.get(x).getSalary()));
			emp.values().forEach(x->System.out.println(x.getRole()));
			
			
			for(Employees x:emp.values()) {
				if(x.getName().length()>2 && x.getName().length()<5) {
					System.out.println(x+"hhhhhhhh");
				}
				
			}
			
			
			
//		Iterator<Employees>e=emp.values().iterator();
//		while(e.hasNext()) {
//			if(e.next().getName().equals("Rohan")) {
//				e.remove();
//			} 
//		}
//		System.out.println(emp);
		
		Iterator<Integer>w=emp.keySet().iterator();
		while(w.hasNext()) {
			Integer z=w.next();
			if(emp.get(z).getRole().equals("HR")){ 
				w.remove();
			} 
		}
		System.out.println(emp+"key set");
		emp.keySet().forEach(x->System.out.println(emp.get(x)));
		
		System.out.println("-----------FlatMap---------------");
		List<Integer>a2=Arrays.asList(10,20,50,30);
		List<Integer>b2=Arrays.asList(60,80,50,30,70);
		List<List<Integer>>merge=Arrays.asList(a2,b2);
		List<Integer>me=merge.stream().flatMap(x->x.stream()).toList();
		System.out.println(me+"FaltMap");
		
		boolean any=emp1.stream().anyMatch(x->x.getName().equals("Krishnan"));
		System.out.println(any);
//		boolean any1= emp1.stream().anyMatch(x -> x.getRole() == 101);
//		System.out.println(any);
		boolean any1 = emp1.stream().anyMatch(x -> x.getRole().equals("101"));
		System.out.println(any1);
		
		//////max salary to print single price (particular)
		Integer maximum=emp1.stream().map(x->x.getSalary()).max(Comparable::compareTo).get();
		System.out.println(maximum+"individual maximum");
		
//		///Min salary whole Object;   
		Employees s=emp1.stream().min(Comparator.comparing(Employees::getSalary)).get();
		System.out.println(s+"whole object minimum");
		
		//2nd Minimum
		List<Employees>minim=emp1.stream().sorted(Comparator.comparing(Employees::getSalary).reversed()).skip(1).limit(0).collect(Collectors.toList());
		System.out.println(min); 
		
		//GroupingBy
		Map<Integer,Long>group=emp1.stream().collect(Collectors.groupingBy(x->x.getSalary(),Collectors.counting()));
		System.out.println(group);
		
		//peek
		List<Employees>hike=emp1.stream().filter(x->x.getAge()>28).peek(x->x.setSalary(x.getSalary()+x.getSalary()*30/100)).toList();
		System.out.println(hike);
		hike.forEach(x->System.out.println(x));
		
		 //to print role,Object
		
//		Map<String,Employees>along=emp1.stream().collect(Collectors.toMap(x->x.getRole(), y->y));
//		System.out.println(along);
		
		//anyMatch
		boolean macth=emp1.stream().anyMatch(x->x.getName().endsWith("l"));
		System.out.println(macth);
		
		//findFirst
		Employees first=emp1.stream().filter(x->x.getAge()==25).findFirst().get();
		System.out.println(first);
		
//	  
		
		
	}
}
class Employees {
	private String name;
	private int age;
	private int id;
	private String role;
	private int salary;
	public Employees(String name, int age, int id, String role, int salary) {
		super();
		this.name = name;
		this.age = age;
		this.id = id;
		this.role = role;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", age=" + age + ", id=" + id + ", role=" + role + ", salary=" + salary
				+ "]";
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
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
}