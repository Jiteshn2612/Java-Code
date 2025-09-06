package JavaCode;

public class count_specific_char_occerance {

	public static void main(String[] args) {
		
		String s="java programming java code";
		int l1=s.length();
		String s1 = s.replaceAll("a", "");
		int l2=s1.length();
		int count=l1-l2;
		System.out.println("No of occerance of a is "+count);
		
	}

}
