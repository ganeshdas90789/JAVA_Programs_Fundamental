package ganesha;

import java.util.Scanner;

public class upper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[][]=new int [3][3];
		int i,j;
		Scanner S=new Scanner(System.in);
		System.out.println("enter the elements in an array:");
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
				if(i<j)
				{
					System.out.println(0);
				}
				else
				{
					System.out.println(a[i][j]);
				}
			}
			System.out.println(" ");
		}

	}

}
