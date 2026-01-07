package ganesha;

public class sort {

	public static void main(String[] args) {
      
		
		int size;
		int a[]= {10,9,8,7,6};
		size=a.length;
		for(int i=0;i<size;i++)
		{
			for(int j=i+1;j<size;j++)
			{
				int temp=0;
				if(a[i]>a[j])
				{
					temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
			
		}
		for( int i=size-1;i>=0;i--)
		{
			System.out.println(a[i]);
			
		}
		
		
	}

}
