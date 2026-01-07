package ganesha;

import java.util.Scanner;

public class vowel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s;
		Scanner S=new Scanner(System.in);
		int i;
		int count=0;
		int count1=0;
		System.out.println("Enter the string:");
		s=S.next();
		int size=s.length();
		System.out.println("the given string is which is required to join the channael at the end point of the life and trhe life start began at the end point of the life  and tht things are more beautiful and somethiong at the different levele at the top of the aarkar level; of the ")
		for(i=0;i<size;i++)
		{
			if(s.charAt(i)=='a' || s.charAt(i)=='e' || s.charAt(i)=='i'|| s.charAt(i)=='o' || s.charAt(i)=='u')
			{
				count++;
			}
			else
			{
				count1++;
			}
				
			
		}
		System.out.println("no.of vowels and consonants are");
		System.out.println(count);
		System.out.println(count1);

	}

	private static char CharAt(int i) {
		// TODO Auto-generated method stub
		return 0;
	}

}
