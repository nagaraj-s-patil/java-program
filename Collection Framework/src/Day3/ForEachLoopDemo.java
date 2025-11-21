package Day3;

public class ForEachLoopDemo {
	public static void main(String[] args) {
		
		int[] a= {10,20,30,40};
		
		for(int i :a) {
			System.out.println(i);
		}
		
		double[] percentage= {99.1,85.9,70,80};
		System.out.println("-----------------------");
		for(double p :percentage) {
			System.out.println(p);
		}
		
		System.out.println("-----------------------");
		
		String[] frouts= {"Apple","Banana","Mango"};
		
		for(String frout : frouts) {
			System.out.println(frout);
		}
	}
}
