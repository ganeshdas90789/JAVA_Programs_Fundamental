package ganesha;

import java.util.Scanner;

public class very {

	public static void main(String[] args) {
       
		
		int a[][]=new int[3][3];
		int b[][]=new int [3][3];
		int c[][]=new int[3][3];
		int i,j;
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the elements in the array:");
		for(i=0;i<3;i++)
		{
			for(j=0;j<3;j++)
			{
				a[i][j]=s.nextInt();

           }
		}
			
		System.out.println("Enter the elements in the 2nd array:");
			for(i=0;i<3;i++)
			{
				for(j=0;j<3;j++)
				{
					b[i][j]=s.nextInt();

	           }
		}
			System.out.println("The resultant matrix is:");
			for(i=0;i<3;i++)
			{
				for(j=0;j<3;j++)
				{
					c[i][j]=a[i][j]+b[i][j];
					System.out.println(c[i][j]);
					
				}
			}
	
	

}
}
