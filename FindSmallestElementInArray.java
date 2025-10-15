package oct11;

//Input:
//5
//10 20 30 40 50
//Output:
//Minimum Number is : 10

import java.util.Scanner;
public class FindSmallestElementInArray {
     public static int findSmallestElementArray(int arr[]) {
    	 int minimum=arr[0];
    	 for(int i=1;i<arr.length;i++) {
    		 if(arr[i]<minimum) {
    			 minimum=arr[i];
    		 }
    	 }
    	 return minimum;
     }
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array :");
		int size=sc.nextInt();
		if(size<=0) {
			System.err.println("Invalid Array Size");
			System.exit(0);
		}
		int arr[]=new int[size];
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		int minimum=findSmallestElementArray(arr);
		System.out.println("Minimum Number is : "+minimum);

	}

}
