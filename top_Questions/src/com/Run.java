package com;

class student{
	
	String name;
	int marks;
	
	student(String name,int marks){
		this.name=name;
		this.marks=marks;
	}
	
	public boolean equals(Object obj) {
		
		if(obj instanceof student) {
			
			student s=(student) obj;
			return s.marks==this.marks;
		}
		return false;
	}
	
	public int hashcode() {
		return Object.hash(marks);
	}
	
	
	@Override
	public String toString() {
		
		return "name is : "+name+" marks "+marks;
	}
	
	
}
public class Run {

	public static void main(String[] args) {
		
		
	}
}
