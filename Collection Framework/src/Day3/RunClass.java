package Day3;
import java.util.*;
public class RunClass {
	public static void main(String[] args) {
		
		ArrayList l=new ArrayList();
		
		l.add(10);
		l.add(20);
		l.add(30);
		
		System.out.println(l);//[10, 20, 30]
		
		l.add(40);
		System.out.println(l);//[10, 20, 30, 40]
		
		l.add(1,50);
		System.out.println(l);//[10, 50, 20, 30, 40]
		
		l.set(1, 200);
		System.out.println(l);//[10, 200, 20, 30, 40]
		
		//Atoboxing
		int a=10;
		Integer b=new Integer(a);
		System.out.println(b+" "+a);
		
		int c=b;
		System.out.println(c);
		
	}
}
