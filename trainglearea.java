package ganesha;


class triangle
{
	int s1,s2,s3;
	triangle()
	{
		s1=3;
		s2=4;
		s3=5;
	}
 public void area()
	{
	 int area1=(s1*s2*s3);
	 System.out.println("the area of the triangle"  + area1);
	 
		
	}
}



public class trainglearea {

	public static void main(String[] args) {
		triangle t1=new triangle();
		t1.area();

		
		
	}

}
