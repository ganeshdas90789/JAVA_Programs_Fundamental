package ganesha;

public class traingle {
	   int a,b,c;
	   double  getArea()
	   {
		  int s=(a+b+c)/2;
		  double area;
		  area=(double) Math.pow(s*(s-a)*(s-b)*(s-c),0.5);
		return area;
	    
		   
	   }
	    
	  
	   
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		traingle t1=new traingle();
		t1.a=2;
		t1.b=5;
		t1.c=6;
		System.out.println(t1.getArea());
		

	}

}
