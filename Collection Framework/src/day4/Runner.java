package day4;

import java.util.ArrayList;

public class Runner {

	public static void main(String[] args) {
		
		Employee e1=new Employee(101, "Ambani");
		Employee e2=new Employee(102,"Elen Mask");
		Employee e3=new Employee(103, "Adani");
		
		ArrayList<Employee> al=new ArrayList<Employee>();
		
		al.add(e1);
		al.add(e2);
		al.add(e3);
		
		for(Employee emp:al) {
			System.out.println(emp);
			System.out.println("--------------");
		}
		System.out.println("+++++++++++++++++++++++++++++");
		for(int i=0;i<al.size();i++) {
			System.out.println(al.get(i));
			System.out.println("-------------------------");
		}
	}
}
