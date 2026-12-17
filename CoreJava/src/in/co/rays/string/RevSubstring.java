package in.co.rays.string;

public class RevSubstring {
	public static void main(String[]args) {
		String sc = "Bhumi Mahajan";
		String a = sc.substring(0,5);
		String b = sc.substring(6,13);
		
		for(int i=a.length()-1;i>=0;i--) {
			System.out.print(a.charAt(i));
		}
		System.out.print(" ");
		for(int i=b.length()-1;i>=0;i--) {
			System.out.print(b.charAt(i));
		}
	}
}
