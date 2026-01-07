package ganesha;

import java.util.Scanner;

public class sparse1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  
		int a[][]=new int [3][3];
		Scanner S=new Scanner(System.in);
		int i,j;
		int count=0;
		System.out.println("enter elements in ana array:");
		for(i=0;i<3;i++)
		{
			for(j=0;j<3;j++)
			{
				a[i][j]=S.nextInt();
				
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
			System.out.println(" matrix is a asparse  matrix");
		}
		else
		{
			System.out.println(" matrix is not a sparse matrix");
		}

	}

}
