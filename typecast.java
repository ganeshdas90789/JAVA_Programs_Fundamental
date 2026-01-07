package ganesha;

public class typecast {
	 
	int rupee;
	int paise;
	 typecast(int rupee , int paise)
	 
	 {

		 this.rupee=rupee;
		 this.paise=paise;
	 }
	 void display()
	 {
		 System.out.println(rupee);
		 System.out.println(paise);
	 }

	public static void main(String[] args) {

		typecast ty=new typecast(12,29);
		ty.display();
		
		
 	}

}
