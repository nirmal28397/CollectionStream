package col3;

public class UseOverflow {

	public static void main(String[] args) {
	Overflow obj=new Overflow ();
	obj.getName();
	}

}

class Overflow {
	public void getName() {
		System.out.println("hello world");
		getName();
	}
}
