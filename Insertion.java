package Data_Structure;

import java.util.Scanner;

public class Insertion {
	static void insert(int arr[]) {
		for(int i=1; i<arr.length; i++) {
			int key=arr[i];
			int j=i-1;
			while(j>=0 && arr[j]>key) {
				arr[j+1]=arr[j];
				j--;
			}
			  arr[j+1]=key;
					
				
			}
		}
	

public static void main(StringExample[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter thr number of Array");
	
	int num= sc.nextInt();
	int arr[]=new int[num];
	
	System.out.println("Enter the Array");
	for(int i=0;i< arr.length; i++) {
		arr[i]=sc.nextInt();
		
	}
	insert(arr);
	for(int i=0; i<arr.length;i++) 
		System.out.print(arr[i] +"");
	
	

}

}

