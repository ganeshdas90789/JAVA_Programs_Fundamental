package ganesha;

import java.util.Scanner;

public class sumof {

	public static void main(String[] args) {
		
		
		int a[][]=new int [3][3];
		
		Scanner S=new Scanner(System.in);
		int i,j;
		System.out.println("enter the elements in the array:");
		for(i=0;i<3;i++)
		{
			for(j=0;j<3;j++)
			{
				a[i][j]=S.nextInt();
						
			}
		}
		for(i=0;i<3;i++)
		{
			int sum=0;
			for(j=0;j<3;j++)
				
			{
				
					sum=sum+a[i][j];
								
			}
			System.out.println(sum  + "");
		}
		for(i=0;i<3;i++)
		{
			int sum1=0;
			for(j=0;j<3;j++)
			{
				sum1=sum1+a[j][i];
				
				
				
			}
		       System.out.println(sum1 + "");
		}
		
	}

}
