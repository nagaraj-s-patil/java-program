package day2;
import java.util.ArrayList;
import java.util.LinkedList;

public class Test {
	public static void main(String[] args) {
		
		ArrayList al=new ArrayList();
		al.add(10);
		al.add(20);
		
		System.out.println("Object of Array list is "+al+" size of Al "+al.size());
		
		LinkedList ls=new LinkedList();
		
		ls.addAll(al);
		
		ls.add(30);

		System.out.println("Object of linked list is "+ls+" size of Ll "+ls.size());
		
	
		
	}
	
}
