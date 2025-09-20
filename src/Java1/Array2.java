package Java1;

public class Array2 {
	public static void main(String[] args) {
		//find maximum number in array
		int a[]= {10,20,30,40,54,75,45,2,9,68,67,99,105,0,6,5};
		
		int max=a[0];
		
		for(int i =0;i<a.length; i++)
		{
			if(a[i]>max)
			{
				max=a[i];
			}
		}
		System.out.println(max);		
	}

}
