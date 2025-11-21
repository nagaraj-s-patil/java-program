package Day1;
import java.util.ArrayList;

public class Demo {
	public static void main(String[] args) {
		
		ArrayList L=new ArrayList();
		
		//add() is used to add an object into the collection
		L.add(10);
		L.add(10);
		L.add(20.30);
		L.add(null);
		L.add("java");
		
		System.out.println(L);
		//toString method atomatacaly overreding 
		
		System.out.println("-----------------");
		//size() is used to return the length of the collection
		System.out.println(L.size());
		
		System.out.println("-----------------");
		//get method is used to return an object based on the index position
		System.out.println(L.get(4));
		
		System.out.println("-----------------");
		//it is chack the data is there or not
		System.out.println(L.contains("java"));
		System.out.println(L.contains("Java"));
		
		System.out.println("-----------------");
		//remove() is used to remove an object based on the index position
		System.out.println(L.remove(0));
		System.out.println(L);
		
		System.out.println("------------------");
		//isEmpty() is used to check if the collection is Empty or not
		System.out.println(L.isEmpty());
		
		//clear() will remove all the objects from the collection
		L.clear();
		System.out.println(L.isEmpty());
		
		System.out.println("===================");

		
		ArrayList x=new ArrayList();
		
		x.add(20);
		x.add(10);
		x.add(30);
		x.add(10);
		x.add(30);
		x.add(10);
		x.add(60);
		System.out.println(x);
		
		System.out.println("---------------");
		//indexof() is used to find the index position of object and first occurrence in case of duplication
		System.out.println(x.indexOf(10));
		System.out.println(x.indexOf(200));
		System.out.println(x.indexOf(60));
		//lastIndexOf() is used to fin d the last position of object
		System.out.println(x.lastIndexOf(10));
		
	}
}
