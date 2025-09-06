package JavaCode;

import java.util.Arrays;

public class Sort_value_Array_By_BubbleMethod {

	public static void main(String[] args) {
		
		int a[]= {5,3,1,2,4};
		System.out.println("Array before sorting "+Arrays.toString(a));
		int n=a.length;
		for(int i=0;i<n-1;i++)		//No of passes
		{
			for(int j=0;j<n-1;j++)		//No of iterations per passes
			{
				if(a[j]>a[j+1])
				{
				int temp=a[j];
				a[j]=a[j+1];
				a[j+1]=temp;
				}
			}
		}
		System.out.println("Arrays after sorting "+Arrays.toString(a));
		
		
	}

}
