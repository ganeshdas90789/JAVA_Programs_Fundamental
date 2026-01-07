package ganesha;

import java.util.Scanner;

public class trans {

	public static void main(String[] args) {
            
		int a[][]=new int [3][3];
		int b[][]=new int [3][3];
		Scanner S =new Scanner (System.in);
		 System.out.println("Enter the elements in the array:");
		 int i,j;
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
				 
				 b[i][j]=a[j][i];
				 
			 }
		 
		 
		 }
		 for(i=0;i<3;i++)
		 {
			 for(j=0;j<3;j++)
			 {
				 System.out.println(b[i][j]);
			 }
			 System.out.println(" ");
		 }
		 
		 
	}

}
