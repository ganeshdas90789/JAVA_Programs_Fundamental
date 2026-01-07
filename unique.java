package ganesha;

import java.util.Scanner;

public class unique {

	public static void main(String[] args) {
         
		int a[][]=new int [3][3];
		Scanner S=new Scanner(System.in);
      System.out.println("enter elements in thye array:");
      int i,j;
      int flag=0;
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
    		  
    		  if(a[i][i]==1)
    		  {
    			  flag++;
    			  break;
    		  }
    	  }
      }
      if(flag==3)
      {
    	  System.out.println("identity");
      }
      else
      {
    	  System.out.println("not identity");
      }
      
				
	}

}
