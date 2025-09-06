package JavaCode;

public class count_words_In_String {

	public static void main(String[] args) {
		
		String s="Welcome to java";
		int count=1;
		
		for(int i=0;i<s.length();i++)
		{
			if( (s.charAt(i)==' ') && (s.charAt(i+1)!=' ') )
			{
				count++;
			}
		}
		System.out.println(count);
	}

}
