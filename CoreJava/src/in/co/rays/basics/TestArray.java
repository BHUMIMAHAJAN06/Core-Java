package in.co.rays.basics;

public class TestArray {
	
	public static void main(String[] args) {
		
		int[] arr = {5, 10, 15, 20, 25};
		//System.out.println("length = "+arr.length);
		
		for(int a:arr) {                // for each loop
    	System.out.println(a);
		}
		
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);     // for loop
		}
		
	}

}
