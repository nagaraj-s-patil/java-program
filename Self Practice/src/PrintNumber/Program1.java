package PrintNumber;

import java.util.Scanner;

public class Program1 {

	public static String removeSpace(String str) {
		char[] ch= str.toCharArray();

		String nstr="";

		for(int i=0;i<ch.length;i++) {
			if(ch[i]!=' ') {
				nstr=nstr+ch[i];
			}
		}
		return nstr;
	}

	public static String sort(String str) {

		char[] ch=str.toCharArray();

		for(int i=0;i<str.length();i++) {
			for(int j=i+1;j<str.length();j++) {

				if(ch[i]>ch[j]) {
					char t=ch[i];
					ch[i]=ch[j];
					ch[j]=t;
				}

			}

		}
		String st=new String(ch);
		return st;
	}
	public static boolean compare(String s1,String s2) {

		if(s1.length()!=s2.length()) {
			return false;
		}
		else {
			s1=s1.toLowerCase();
			s2=s2.toLowerCase();

			s1=sort(s1);
			s2=sort(s2);

			char[] ch1=s1.toCharArray();
			char[] ch2=s2.toCharArray();

			for(int i=0;i<ch1.length;i++) {

				if(ch1[i]!=ch2[i]) {
					return false;
				}
			}

			return true;
		}
	}


	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		String s1=sc.nextLine();
		String s2=sc.nextLine();

		s1=removeSpace(s1);
		s2=removeSpace(s2);

		boolean b=compare(s1,s2);

		if(b) {
			System.out.println("true");
		}
		else
			System.out.println("false");

		sc.close();
	}


}
