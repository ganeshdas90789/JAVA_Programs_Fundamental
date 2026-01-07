package ganesha;

public class star {

	public static void main(String[] args) {
		int i,j;
		for(i=0;i<5;i++)
		{
			for(j=0;j<5;j++)
			{
				if(i==0 || i==4)
				{
				System.out.println("*");
				}
				else
				{
					if(j==0 || j==4)
					{
					System.out.println("*");
					}
					else
					{
						System.out.println(" ");
					}
				}
			}
			System.out.println();

			
		}
		
	}

}
