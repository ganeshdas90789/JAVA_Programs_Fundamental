package ganesha;

import java.util.Scanner;

public class sting2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String Str;
		Scanner S=new Scanner(System.in);
		int i;
		
		String rev="";
		System.out.println("Enter the string:");
		Str=S.next();
		int size=Str.length();
		for(i=size-1;i>=0;--i)
		{
			rev=rev+Str.charAt(i);
		}
		System.out.println(rev);
		
		
		
		
		
		
		
		
	}

}
