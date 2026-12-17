package in.co.rays.string;

public class OccuranceNum {
	public static void main(String[]args) {
		String sc = "go204l7ge";
		int count =0;
			for(int i=0;i<sc.length();i++) {
				if(Character.isDigit(sc.charAt(i))) {
					System.out.println(sc.charAt(i));
					count++;
				}
		}
		System.out.println("count = "+count);
	}
}
