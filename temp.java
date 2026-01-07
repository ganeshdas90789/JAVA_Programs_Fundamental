package ganesha;

import java.util.Scanner;

public class temp {

	public static void main(String[] args) {
		     double t;
		     double c;
		     System.out.println("enter temperature in farenhite:");
		     Scanner s=new Scanner(System.in);
		     t=s.nextDouble();
		     c=(t-32)*5/9;
		     System.out.println(c);

	}

}
