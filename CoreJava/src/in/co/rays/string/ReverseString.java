package in.co.rays.string;

public class ReverseString {
	public static void main(String[]args) {
		String sc = "google";
		
		for(int i=sc.length()-1;i>=0;i--) {
			System.out.print(sc.charAt(i));
		}
	}
}
