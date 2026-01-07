package ganesha;

public class testsleep extends Thread {
	public void run()
	{
		for(int i=1;i<=10;i++)
		{
			try
			{
				Thread.sleep(1000);
			}
			catch(InterruptedException e)
			{
				System.out.println(e);
			}
				System.out.println(i);
			//System.out.println("Thi is the last line of the code");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		testsleep t1=new testsleep();
		testsleep t2=new testsleep();
		t1.start();
		t2.start();

	}

}
