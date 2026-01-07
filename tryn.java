package ganesha;

public class tryn {
	static void check(int age) throws ArithmeticException
	{
		if(age<18)
		{
			throw new ArithmeticException("Access Denied");
		}
		else
		{
			System.out.println("Acces  granted");
		}
		
	}

	public static void main(String[] args) {
	check(15);
	
	
	
	
	
	}
	
}
