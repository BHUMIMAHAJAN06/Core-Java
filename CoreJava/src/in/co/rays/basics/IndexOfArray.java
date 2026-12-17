package in.co.rays.basics;

public class IndexOfArray {
	public static void main(String[]args){
		int[] arr = {5,10,15,20,25};
		int n = 2;
		int temp = -1;
		for(int i=0;i<arr.length;i++) {
			if(n == arr[i]) {
				temp = i;
			}
			
		}
		System.out.println(temp);
		
	}	

}
