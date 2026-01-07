package ganesha;

import java.util.Scanner;

public class temperature {

	public static void main(String[] args) {
		     int temp;
		     System.out.println("enter the temperature in celsious:");
		     Scanner s=new Scanner(System.in);
		     temp=s.nextInt();
		     if(temp<=0)
		     {
		    	 System.out.println("solid");
		    	 
		     }
		     else if(temp>=100)
		     {
		    	 System.out.println("gas");
		     }
		     else
		     {
		    	 System.out.println("liquid");
		     }
	}

}
