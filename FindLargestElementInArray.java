package oct11;

//test case :1
//Input:
//5
//10 20 30 40 50
//Output:
//Largest element: 50

import java.util.Scanner;
public class FindLargestElementInArray {
      public static int findLargestElementArray(int arr[]) {
    	  int max=arr[0];
    	  for(int i=1;i<arr.length;i++) {
    		  if(arr[i]>max) {
    			  max=arr[i];
    		  }
    	  }
    	  return max;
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
		int max=findLargestElementArray(arr);
		System.out.println("Maximum Number is : "+max);
	}
}
