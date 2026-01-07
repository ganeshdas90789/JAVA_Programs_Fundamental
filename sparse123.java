package ganesha;

import java.util.Scanner;

public class sparse123 {

	public static void main(String[] args) {

		
		int a[][]=new int [3][3];
		int i,j;
		int count=0;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the element sin the array:");
		for(i=0;i<3;i++)
		{
			for(j=0;j<3;j++)
			{
				a[i][j]=s.nextInt();
				
			}
		}
		for(i=0;i<3;i++)
			
		{
			for(j=0;j<3;j++)
			{
				if(a[i][j]==0)
				{
					count++;
				}
			}
		}
		if(count>4.5)
		{
			System.out.println("matrix is sparse matrix");
		}
		else
		{
			System.out.println("matrix is nota sparse matrix");
		}
	}

}
