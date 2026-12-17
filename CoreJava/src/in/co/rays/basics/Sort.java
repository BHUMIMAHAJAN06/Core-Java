package in.co.rays.basics;
public class Sort {
	public static void main(String[]args) {
		int [] arr = {15,2,6,12,8,14};
		int c =0;
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i] > arr[j]) {
					c=arr[j];
					arr[j]=arr[i];
					arr[i] = c;
				}
			}
			System.out.println(arr[i]);
		}
	}
}
