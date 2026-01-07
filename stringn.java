package ganesha;

import java.util.Scanner;

public class stringn {

	public static void main(String[] args) {

		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string:");
		String str=sc.nextLine();
		System.out.println("Enter the value of n:");
		int n=sc.nextInt();
		int temp=0;
		int chars=str.length()/n;
		String [] newstr=new String[n];
		if(str.length()%n!=0)
		{
			System.out.println("invalid type please try again");
		}
		else
		{
			for(int i=0;i<str.length();i=i+chars)
			{
				
				
				
				
				String part= str.substring(i,i+chars);
				newstr[temp]=part;
				temp++;
				
			}
			
			System.out.println("o dividing the string into sub parts");
			for(int i=0;i<newstr.length;i++)
			{
				System.out.println(newstr[i]);
			}
		}
		
		
	}

}
