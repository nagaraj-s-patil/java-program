package com;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

class Employee implements Comparable<Employee>{

	String name;
	int id;

	Employee(String name,int id){
		this.id=id;
		this.name=name;
	}
	@Override
	public int compareTo(Employee e) {

		return this.name.compareTo(e.name);
	}
	@Override
	public String toString() {
		return "Employee { Name :"+name+" id :"+id+" }";
	}


}
public class Main {
	public static void main(String[] args) {

		TreeMap<Employee, String> treemap=new TreeMap<Employee, String>();
		
		Employee e1=new Employee("nagu", 101);
		Employee e2=new Employee("mallu", 101);
		Employee e3=new Employee("sai", 103);
		Employee e4=new Employee("sai", 104);
		
		treemap.put(e1, "developer");
		treemap.put(e2, "tester");
		treemap.put(e3, "desiner");
		
		Iterator<Map.Entry<Employee, String>> it=treemap.entrySet().iterator();
		
	
		
		treemap.forEach((key,value) ->
					System.out.println("Employee: "+ key + ", Role: "+value)
		
				);
		
		
		
		
	}
} 