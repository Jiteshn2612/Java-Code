package JavaCode;

public class Find_missing_No_In_Array {

	public static void main(String[] args) {
		int a[]= {1,2,3,4,6,7,8,9,10};
		int sum1=0;
		
		for(int i=0; i<a.length;i++)
		{
			sum1=sum1+a[i];
		}
		
		int sum2=0;
		for(int i=1;i<+10;i++)
		{
			sum2=sum2+i;
		}
		
		System.out.println("missing no is "+(sum1-sum2));
		
	}

}
