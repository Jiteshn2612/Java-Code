package JavaCode;

public class Largest_no_array {

	public static void main(String[] args) {
		
		int num[]= {20,54,788,54,3,863};
		int larg=num[0];
		
		for(int i=1; i<num.length; i++)
		{
			if(num[i]>larg)
			{
				larg=num[i];
			}
		}
		System.out.println(larg);
		
	}

}
