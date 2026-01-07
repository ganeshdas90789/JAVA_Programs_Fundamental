package ganesha;

public class th3 extends Thread {
	
	public void run()
	{
		System.out.println("The numbers from 1-10 are");
		for( int i=1;i<=10;i++)
		{
			System.out.println(i);
			
		}
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         
		th3 t1=new th3();
		Thread t2=new Thread(t1);
		t2.start();
	}

}
