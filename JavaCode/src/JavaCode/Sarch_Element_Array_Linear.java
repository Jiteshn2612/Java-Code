package JavaCode;

public class Sarch_Element_Array_Linear {

	public static void main(String[] args) {
		
		int arr[]= {10,20,30,40,50};
		int search=40;
		boolean flag=false;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==search)
			{
				System.out.println(search+" is present in Arraylist");
				flag=true;
				break;
			}		
		}
		if(flag==false)
		{
			System.out.println(search +" is not present in Arraylist");
		}
		
	}

}
