package JavaCode;

public class SunOfArray {

	public static void main(String[] args) {
		
		int a[]= {5,2,3,9};
		int sum=0;
		
		for(int i=0; i<a.length;i++)
		{
			sum=sum+a[i];
		}
		
		//Enhanced for loop
	/*	for(int value:a)
		{
			sum=sum+value;
		}
	*/
		System.out.println("Sum of array is "+sum);
		
		
	}

	
}
