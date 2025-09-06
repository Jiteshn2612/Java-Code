package JavaCode;

public class upperCase_To_LowerCase {

	public static void main(String[] args) {
		
		 String str = "HELLO JAVA";
	        StringBuilder sb = new StringBuilder();

	        for (char ch : str.toCharArray()) {
	            if (ch >= 'A' && ch <= 'Z') {
	                sb.append((char)(ch + 32)); // ASCII trick
	            } else {
	                sb.append(ch);
	            }
	        }

	        System.out.println("Original: " + str);
	        System.out.println("Lowercase: " + sb.toString());
		
		
	}

}
