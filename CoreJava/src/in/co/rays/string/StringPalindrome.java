package in.co.rays.string;

public class StringPalindrome {
	public static void main(String[]args) {
		String ch = "";
		String sc = "google";
		for(int i=sc.length()-1;i>=0;i--) {
			ch = ch + sc.charAt(i);
		}
		if(sc.equals(ch)) {
			System.out.println("String is palindrome");
		} else {
			System.out.println("String is not palindrome");
		}
	}
}
