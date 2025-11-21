package PrintNumber;

import java.util.Scanner;

public class program2 {

	public	static	void	main(String[]	args)	
	{
		Scanner	sc=new	Scanner(System.in);
		System.out.println("enter	the	string");
		String	s=sc.nextLine();
		String	nst="";
		int	nc=0;
		for	(int i=0; i<=s.length();i++	)
		{
			if	(s.charAt(i)==' ' || i==s.length())
			{
				nst=nst +" "+ nc+" ";
				nc=0;
			}
			else
			{
				
				nc++;
				nst=nst + s.charAt(i);
			}
		}

		System.out.println	("no of	character in each word in a	string	is "+ nst);
	}
}