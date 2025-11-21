package day2;

import java.util.*;

public class Runner {
	public static void main(String[] args) {

		ArrayList al=new ArrayList();
		al.add(10);
		al.add(20);

		System.out.println("Object of Array list is "+al+" size of al "+al.size());

		LinkedList ls=new LinkedList();

		ls.addAll(al);
		ls.add(30);

		System.out.println("Object of linked list is "+ls+" size of ll "+ls.size());

		System.out.println("------------------");
	}
}
