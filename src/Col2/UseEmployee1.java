package Col2;

public class UseEmployee1 {
	public static void main (String []args) {
		Employee1 m1=new Employee1("Arun",21,"male",7001,"supervisor",18000);
		Employee1 m2=new Employee1 ("Akash",25,"male",8001,"Engineer",25000);
		Employee1 m3=new Employee1 ("meena",28,"Female",6001,"Accountant",20000);
		Employee1 m4=new Employee1 ("Banu",22,"Female",4001,"Technician",27000);
		Employee1 m5=new Employee1 ("Sekar",30,"Male",8002,"Sr.Engineer",40000);
		Employee1 m6=new Employee1 ("Kishore",35,"Male",1001,"Assistant",22000);
		Employee1 m7=new Employee1 ("pavithra",24,"Female",5001,"Manager",50000);
		Employee1 m8=new Employee1 ("meena",22,"Female",3001,"Desinger",35000);
	
	}

}

 class Employee1 {
	 private String name;
	 private int age;
	 private String gender;
	 private int id;
	 private String role;
	 private int salary;
	@Override
	public String toString() {
		return "Employee1 [name=" + name + ", age=" + age + ", gender=" + gender + ", id=" + id + ", role=" + role
				+ ", salary=" + salary + "]";
	}
	public Employee1(String name, int age, String gender, int id, String role, int salary) {
		super();
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.id = id;
		this.role = role;
		this.salary = salary;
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
