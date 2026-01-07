package ganesha;

public class student2 {
	int rollno;
	 int phno;
	 int phno1[]=new int [20];
	String address;
	String name;
	

	public static void main(String[] args) {
		student2 s2=new student2();
		s2.address="patrapur";
		s2.name="sam";
	    s2.phno=23445555;
		s2.rollno=21;
		System.out.println(s2.address +" " + s2.name+" " +s2.phno+" " + s2.rollno);
		student2 s3=new student2();
		s3.address="berhampur";
		s3.name="john";
	    s3.phno=282828092;
		s3.rollno=23;
		System.out.println(s3.address +" " + s3.name+" " +s3.phno+" " + s3.rollno);

		
		
		

	}

}
