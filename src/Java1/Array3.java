package Java1;

public class Array3 {
	public static void main(String[] args) {
		//find smallest number
		int a[]= {10,20,30,40,54,75,45,2,9,68,67,99,105,8,6,5};
		
		int min=a[0];
		
		for(int i =0;i<a.length;i++)
		{
			if(a[i]<min)
			{
				min=a[i];
			}
		}
		System.out.println("smallest number is " + min);
	}

}
