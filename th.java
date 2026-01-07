package ganesha;

public class th extends Thread {
	public void run()
	{
		System.out.println("Thread is running..");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		th t1=new th();
		t1.start();

	}

}
