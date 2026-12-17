package in.co.rays.basics;

public class MaxNumber {
	public static void main(String[]args) {
		int [] arr = {12,3,6,15,4,10};
		int max = arr[0];
		for(int a:arr) {
			if(a > max) {
				max = a;
			}
		}
		System.out.println("maximum element : "+max);
	}
}
