package Col2;

import java.util.HashMap;
import java.util.Iterator;

public class UseMachine {

	public static void main(String[] args) {
		Cars c1= new Cars ("BMW",15000,true,"blue","101");
		Cars c2=new Cars ("Audi",140000,false,"black","102");
		Cars c3=new Cars("Mercedes",18000,true,"White","103");
		Cars c4=new Cars ("Tata",190000,true,"Red","104");
	 	HashMap<Integer,Cars> c=new HashMap<>();
		c.put(c1.getPrice(), c1);
		c.put(c2.getPrice(), c2);
		c.put(c3.getPrice(), c3);
		c.put(c4.getPrice(), c4);
		
	c.keySet().forEach(x->System.out.println(c.get(x)));
		System.out.println("--------Values------------");
	c.values().forEach(x->System.out.println(x));
		
	 	System.out.println("----------to print keySet---------------");
		for(Integer y:c.keySet()) {
			System.out.println(y);
		}
		System.out.println("------Enhanced forLoop-Using Keyset print whole Object-----------");
	    for(Integer y:c.keySet()) {
		     System.out.println(c.get(y));
	 }
	   System.out.println("----BY Using VALUES");
	   	for(Cars x:c.values()) {
	   		if(x.getBrand().length()%2==0) {
	   			System.out.println(x.getBrand());
	   		}
	   	}
	   	System.out.println("------MaxBrandLength using Keyset------------");
	   	 Cars max=c.get(c1.getPrice());
	   	 
	   	 
	   	for(Integer x:c.keySet()) {
	   		if(max.getBrand().length()<c.get(x).getBrand().length()) {
	   			max=c.get(x);	
	   		}
	   	}
	   	System.out.println(max+"values");
		System.out.println("------MinPrice using Values------------");
		Cars min=c.get(c2);
		for(Cars x:c.values()) {
			if(max.getPrice()>x.getPrice()){
				min=(x);
			}
		}
		System.out.println(min); 
		
		System.out.println("---------Brand123 Maximum--------");
		 	Cars max1=c.get(c1.getPrice());
		for(Integer x:c.keySet()) {
			 if(max1.getBrand().length()<c.get(x).getBrand().length()) {
				 max1=c.get(x);
			 } 
		}  
		System.out.println(max1+"n");
			
			Cars max2=c1 ;
			for(Cars s:c.values()) {
				if(max2.getBrand().length()<s.getBrand().length()) {
					max2=s;
				} 
			}
			System.out.println(max2+"Brand Length values");
		
		
		
		
		
		
		
		
		System.out.println("---------Iterator Using KeySet---------");
		Iterator<Integer>price=c.keySet().iterator();
		while(price.hasNext()) {
			int a=price.next();
			if(c.get(a).getPrice()>20000) {
				price.remove();
			}
		}
		System.out.println(c);
		System.out.println("-----------new--------");
		c.values().forEach(x->System.out.println(c.get(x)));
		
		System.out.println("---------brandLastCharacterPrint Using forEach-with KeyValue and Value----------");
		c.keySet().forEach(x->System.out.println(c.get(x).getBrand().charAt(c.get(x).getBrand().length()-1)));
		c.values().forEach(x->System.out.println(x.getBrand().charAt(x.getBrand().length()-1)));
		  System.out.println("-----------MaxBrandLength------------");
		
		
	}
}
class Cars {
	private String brand;
	private int price;
	private boolean warranty;
	private String color;
	private String model;
	
	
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
	public boolean isWarranty() {
		return warranty;
	}
	public void setWarranty(boolean warranty) {
		this.warranty = warranty;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public Cars(String brand, int price, boolean warranty, String color, String model) {
		super();
		this.brand = brand;
		this.price = price;
		this.warranty = warranty;
		this.color = color;
		this.model = model;
	}
	public Cars(String brand2, int price2, boolean warranty2, String color2, int i) {
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Cars [brand=" + brand + ", price=" + price + ", warranty=" + warranty + ", color=" + color + ", model="
				+ model + "]";
	}
	
}