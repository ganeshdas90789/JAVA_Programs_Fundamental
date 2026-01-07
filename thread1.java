package ganesha;

public  class thread1 implements Runnable {
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("Thread has ended");
	}

	public static void main(String[] args) {
		thread1 t = new thread1();
	
	Thread t1=new Thread(t);
	t1.start();
	System.out.println("hi");
		
		
	
	}

}
