package day4;

import java.util.ArrayList;

public class Test {

	public static void main(String[] args) {
		
		Student s1=new Student(10,"tom");
		Student s2=new Student(11,"jerry");
		Student s3=new Student(12,"smith");
		
		ArrayList<Student> l=new ArrayList<Student>();
		
		l.add(s1);
		l.add(s2);
		l.add(s3);
		
		for(Student obj:l) {
			System.out.println(obj);
			System.out.println("age : "+obj.age+" name :"+obj.name);
			System.out.println("------------------------");
			
		}
		
	}
}
