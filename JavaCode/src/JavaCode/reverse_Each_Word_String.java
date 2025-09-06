package JavaCode;

public class reverse_Each_Word_String {

	public static void main(String[] args) {
		
		String str="Welcome to java";
		String reverseString="";
		
		String[] word=str.split(" ");
		for(String w:word)
		{
			String reverseword=" ";
			for(int i=w.length()-1;i>=0;i--)
			{
				reverseword=reverseword+w.charAt(i);
			}
			
			reverseString=reverseString+reverseword;
		}
		
		System.out.println(reverseString);
		
		
	}

}
