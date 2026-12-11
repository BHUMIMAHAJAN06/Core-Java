package in.co.rays.string;

public class Heapandliteral {
	public static void main(String[]args) {
		String str = "Rays";
		String str1 = "Rays";
		System.out.println(str == str1);
		
		String name = new String("Rays");
		String name1 = new String("Rays");
	//	System.out.println(name == name1);
		
		System.out.println(name.equals(name1));
	}
}
