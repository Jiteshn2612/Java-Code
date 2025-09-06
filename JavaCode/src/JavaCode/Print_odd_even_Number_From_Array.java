package JavaCode;

public class Print_odd_even_Number_From_Array {

	public static void main(String[] args) {
		int a[]= {1,2,3,4,5,6};
		System.out.println("Print even number..");
		for(int i=0; i<a.length; i++)
		{
			if(a[i]%2==0)
				System.out.println(a[i]);
		}
		System.out.println("Print odd number..");
		for(int i=0; i<a.length; i++)
		{
			if(a[i]%2!=0)
				System.out.println(a[i]);
		}
	}

}
