package oct11;

import java.util.Scanner;

public class SumOfArray {
	public static void sumOfArray(int arr[]) {
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
		}
		System.out.println("Sum of Array is : "+sum);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Array Size : ");
		int size=sc.nextInt();
		if(size<=0) {
			System.err.println("Array size must greater than 0");
			System.exit(0);
		}
		int arr[]=new int[size];
		System.out.println("Enter Array Element :");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		sumOfArray(arr);
	}
}
