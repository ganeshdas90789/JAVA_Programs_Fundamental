package ganesha;

 abstract public class tilu {
 
	 	void show() 
	 	{ 
	 	 	System.out.println("It is SUPER show"); 
	 	} 
	 	abstract void display(); 
	} class hu extends Hello 
	{ 
	 	void display() 
	 	{ 
	 	 	System.out.println("It is SUB show"); 
	 	} 
	} class hy
	{  public static void main(String s[]) 
	 	{ 
	 	 	hu ob=new hu(); 
	 	 	ob.show();  	 	
	 	 	ob.display(); 
	 	} 
	} 

