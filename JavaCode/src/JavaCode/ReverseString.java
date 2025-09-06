package JavaCode;

public class ReverseString {

	public static void main(String[] args) {
		String str="ABCD";
		String rev=" ";
	//Approach 1--using CharAt	
		/*int leng=str.length();		//4
		for(int i=leng-1;i>=0;i--)   //-3-2-1-0-
		{
			rev=rev+str.charAt(i);		//D-C-B-A
		}
		System.out.println("Reverse string is "+rev);
		*/	
		
		//Approach 2 -- using Character Array
		char a[]=str.toCharArray(); // save tring in A[] array
		int len=a.length;			//lenghth of array
		for(int i=len-1;i>=0;i--)	//3-2-1-0
		{
			rev=rev+a[i];			//D-C-B-A
		}
		System.out.println(rev);
		
	//Approach 3	--using StringBuffer Class
		/*StringBuffer sb=new StringBuffer(str);
		System.out.println(sb.reverse());
		 */
		
		
		
		
		
		 
	}

}
