package in.co.rays.string;

public class Ocurrance {
	public static void main(String[]args) {
		String sc = "google";
		
		int count = 0;
		
		
		for(char ch='a';ch<='z';ch++){
			for(int i=0;i<sc.length();i++) {
				
				if(sc.charAt(i)==ch) {
					count++;	
				}
			}
			if(count>0) {
				System.out.println(ch +"="+ count);
				count = 0;
			}
		}
	}
}
