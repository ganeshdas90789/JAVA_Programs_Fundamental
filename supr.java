package ganesha;


class super1{
	int a1=10;
	
}
class super2 extends super1{
	int a1=20;

void print()
{
	System.out.println(a1);
	System.out.println(super.a1);
}
}

public class supr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		super2 sup=new super2();
		sup.print();

	}

}
