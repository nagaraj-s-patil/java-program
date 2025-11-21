package PrintNumber;

import java.util.Scanner;

//Write	a	program	to	display	sum	of	1	to	N	numbers?
public class PrintNumber {
	public static void main(String[] args) {
		System.out.println("Enter youer number");
		Scanner sc=new Scanner(System.in);

		int n=sc.nextInt();
		int sum=0;
		for(int i=1;i<=n;i++) {
			sum+=i;
		}
		System.out.println("sum of 1 to "+n+" is "+sum);
	}
}
