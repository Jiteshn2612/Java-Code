package JavaCode;

import java.util.Arrays;

public class Check_Array_Is_Equal {

	public static void main(String[] args) {
		
		int a1[]= {1,2,3,4,5};
		int a2[]= {1,2,3,4,5};
		
	/*	boolean status=Arrays.equals(a1, a2);
		
		if(status ==true)
		{
			System.out.println("Arrays are equal");
		}
		else
		{
			System.out.println("Arrays are not equal");
		}
	*/
		
		boolean sts=true;
		if(a1.length==a2.length)
		{
			for(int i=0;i<a1.length;i++)
			{
				if(a1[i]!=a2[i])
				{
					sts=false;
				}
			}
		}
		else
		{
			sts=false;
		}
		
		if(sts==true)
		{
			System.out.println("Arrays are equal");
		}
		else
		{
			System.out.println("Arrays are not equal");
		}
		
		
		
	}

}
