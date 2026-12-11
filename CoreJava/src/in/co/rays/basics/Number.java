package in.co.rays.basics;

import java.util.Scanner;

public class Number {
	public static void main(String[]args) {
		System.out.println("Enter a number : ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		int i =1;
		while(n>0) {
			if(n%2 == 0) {
				n = n/2;
			}
			else {
				n = n-1;
			}
			i++;
		}
		System.out.println("Number of steps : "+i);
				
	}

}
