package col3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class UseMobile {
	public static void main(String[] args) {
		Mobile m1=new Mobile("Apple",15000,"Blue",14,true);
		Mobile m2=new Mobile("Samsung",25550,"Red",10,true);
		Mobile m3=new Mobile("LG",15000,"Black",12,false);
		Mobile m4=new Mobile("LG",10000,"white",15,true);
		Mobile m5=new Mobile("MI",17000,"Sapphire",11,false);
		
		ArrayList<Mobile>mob=new ArrayList<>();
		mob.add(m1);
		mob.add(m2);
		mob.add(m3);
		mob.add(m4);
		mob.add(m5);
		
		
		List<Mobile>Object=mob.stream().filter(x->x.getColor().length()>4).collect(Collectors.toList());
		Object.forEach(x->System.out.println(x)); 
		System.out.println("--------------------------------");
		
	List<String>Color=mob.stream().map(x->x.getColor()).collect(Collectors.toList());
	System.out.println(Color);
	System.out.println("---------------------------------------");
		Long count=mob.stream().map(x->x.getColor()).count();
		System.out.println(count);
		System.out.println("---------------distinct---------------");
		 
    List<String>brand=mob.stream().map(x->x.getBrand()).distinct().collect(Collectors.toList());  
    System.out.println(brand+"distinct");
    System.out.println("----------------------------------");
    List<Integer>sort=mob.stream().map(x->x.getPrice()).sorted().collect(Collectors.toList());
    System.out.println(sort);
    System.out.println("------------ReverseOrder-individual value---------");
   List<Integer>reverse=mob.stream().map(x->x.getPrice()).sorted(Comparator.reverseOrder()).collect(Collectors.toList());
   System.out.println(reverse);
   System.out.println("-----------Reverse order-individual Value---------");
   List<Integer>skip=mob.stream().map(x->x.getPrice()).sorted(Comparator.reverseOrder()).skip(1).limit(1).collect(Collectors.toList());
   System.out.println(skip);
   System.out.println("---hjjjjjjjjjjjjjjjjjjjjjjjjj-------------");
   List<Mobile>warranty=mob.stream().filter(x->x.isWarranty()==true).skip(1).collect(Collectors.toList());
   System.out.println(warranty);
   System.out.println("-----GetPrice  individual-------------------------");
   Integer max1=mob.stream().map(x->x.getPrice()).max(Comparable::compareTo).get();
   System.out.println(max1);
    System.out.println("---------GetPrice-Max-Object-----------------");
   Mobile max=mob.stream().max(Comparator.comparing(Mobile::getPrice)).get();
   System.out.println(max);
   System.out.println("---------------2MAX---------------------");
   //2nd  max object
  List< Mobile >SecondMax=mob.stream().sorted(Comparator.comparing(Mobile::getPrice).reversed()).skip(1).limit(2).collect(Collectors.toList());
   System.out.println(SecondMax);
   System.out.println("----------------FindFirst---------------------------");
   Mobile findFirst =mob.stream().filter(x->x.getBrand().length()>4).findFirst().get();
   System.out.println(findFirst);
   System.out.println("--------anyMatch---------------");
   boolean match=mob.stream().anyMatch(x->x.getBrand().startsWith("S"));  
   System.out.println(match);
   System.out.println("----------------------");
   List<Integer>num=Arrays.asList(10,20,30,5,2);
   List<Integer>num1=Arrays.asList(1,5,8,20,4);
   List<List<Integer>>merge=Arrays.asList(num,num1);
   System.out.println(merge);
   System.out.println("------FlatMap-------------------------");
   List<Integer>combine=merge.stream().flatMap(x->x.stream()).collect(Collectors.toList());
   System.out.println(combine);
   System.out.println( "--------------toSet----------");
  
   Set<Integer>setPrice=mob.stream().map(x->x.getPrice()).collect(Collectors.toSet());
   System.out.println(setPrice);
   System.out.println("------------toMap----");
   Map<String,Mobile>obj=mob.stream().collect(Collectors.toMap(x->x.getBrand(), y->y));
   System.out.println(obj);
   System.out.println("--------------------");
    Integer summingInt=mob.stream().collect(Collectors.summingInt(z->z.getPrice()));
   System.out.println(summingInt);
   System.out.println("------------Grouping---------");
   Map<Boolean,Long>group=mob.stream().collect(Collectors.groupingBy(x->x.isWarranty(),Collectors.counting()));
   System.out.println(group);
   
   Map<String,Long>grp=mob.stream().collect(Collectors.groupingBy(x->x.getBrand(),Collectors.counting()));
   System.out.println(grp);
   System.out.println("-----------peek------------");
   List<Mobile>hike=mob.stream().filter(x->x.getSize()>15).peek(x->x.setPrice(x.getPrice()+x.getPrice()*30/100)).collect(Collectors.toList());
   System.out.println(hike);
   
   List<Mobile>dist=mob.stream().distinct().collect(Collectors.toList());
   
  // System.out.println(dist);
   dist.forEach(x->System.out.println(x));
   
    }
}

class Mobile {
	private String brand;
	private  int price;
	private String color;
	private int size;
	private boolean isWarranty;
	
	public Mobile(String brand, int price, String color, int size, boolean isWarranty) {
		super();
		this.brand = brand;
		this.price = price;
		this.color = color;
		this.size = size;
		this.isWarranty = isWarranty;
	}
	@Override
	public String toString() {
		return "Moblie [brand=" + brand + ", price=" + price + ", color=" + color + ", size=" + size + ", isWarranty="
				+ isWarranty + "]";
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public int getSize() {
		return size;
	}
	public void setSize(int size) {
		this.size = size;
	}
	public boolean isWarranty() {
		return isWarranty;
	}
	public void setWarranty(boolean isWarranty) {
		this.isWarranty = isWarranty;
	}
}
