package PrintNumber;

import java.util.Scanner;
// Write	a	program	to	check	given	number	is	EVEN	or	ODD?
public class EvenOrOdd {

	public static void main(String[] args) {

		System.out.println("Enter youer number");
		Scanner sc=new Scanner(System.in);
		
		int n=sc.nextInt();
		if(n%2==0) {
			System.out.println("Even number");
		}
		else
			System.out.println("Odd number");

	}
}
