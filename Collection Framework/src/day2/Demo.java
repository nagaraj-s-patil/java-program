package day2;
import java.util.LinkedList;
public class Demo {
	public static void main(String[] args) {
		
		LinkedList ls=new LinkedList();
		
		ls.add(10);
		ls.add(20);
		ls.add(30);
		ls.add(40);
		
		System.out.println(ls);
		
		System.out.println("------------------");
		
		for(int i=0;i<ls.size();i++) {
			System.out.println(ls.get(i));
		}
		
		System.out.println("-------reverse---------");
		for(int i=ls.size()-1;i>=0;i--) {
			System.out.println(ls.get(i));
		}
		
	}
	
}
