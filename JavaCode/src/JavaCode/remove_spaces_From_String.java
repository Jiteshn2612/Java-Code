package JavaCode;

public class remove_spaces_From_String {

	public static void main(String[] args) {
		String str= "This    is     an    automation  ";
		String str1 = str.replaceAll("\\s", "");
		System.out.println(str1);
	}

}
