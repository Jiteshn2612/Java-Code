package JavaCode;

public class Find_Duplicate_Array {

	public static void main(String[] args) {
		
		String arr[]= {"java","python","ruby","c#","ruby","java"};
		boolean flag=false;
		for(int i=0;i<arr.length;i++) 
		{
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]==arr[j])
				{
					System.out.println("Duplicate entery is "+arr[i]);
					flag=true;
				}
			}
		}
		if(flag==false)
		{
			System.out.println("No duplicate entery");
		}
		
		
	}

}
