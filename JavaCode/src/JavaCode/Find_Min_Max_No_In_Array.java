package JavaCode;

public class Find_Min_Max_No_In_Array {

	public static void main(String[] args) {
		
		int a[]= {50,30,90,10,80};
		int min=a[0];
		for(int i=1;i<a.length;i++)
		{
			if(a[i]<min)
				min=a[i];
		}
		System.out.println("Min = "+min);
		int max=a[0];
		for(int i=1;i<a.length; i++)
		{
			if(a[i]>max)
				max=a[i];
		}
		System.out.println("Max = "+max);
		
		
		
	}

}
